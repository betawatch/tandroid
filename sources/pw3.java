// default package

import android.graphics.Canvas;
import android.graphics.Point;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Random;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class pw3 implements fq7 {
    public static final HashSet P = new HashSet();
    public static final HashSet Q;
    public mw3 H;
    public qt4 I;
    public final FrameLayout K;
    public final a89 L;
    public final long M;
    public final long N;
    public HashMap O;
    public final ku1 a;
    public int b;
    public jpd c;
    public boolean n;
    public String w;
    public boolean d = false;
    public final HashMap e = new HashMap();
    public final HashMap f = new HashMap();
    public final Random h = new Random();
    public int r = -1;
    public long s = 0;
    public final ArrayList x = new ArrayList();
    public final ArrayList y = new ArrayList();
    public final ArrayList J = new ArrayList();

    static {
        HashSet hashSet = new HashSet();
        Q = hashSet;
        hashSet.add("0⃣");
        hashSet.add("1⃣");
        hashSet.add("2⃣");
        hashSet.add("3⃣");
        hashSet.add("4⃣");
        hashSet.add("5⃣");
        hashSet.add("6⃣");
        hashSet.add("7⃣");
        hashSet.add("8⃣");
        hashSet.add("9⃣");
    }

    public pw3(ku1 ku1Var, FrameLayout frameLayout, a89 a89Var, int i, long j, long j2) {
        this.a = ku1Var;
        this.K = frameLayout;
        this.L = a89Var;
        this.b = i;
        this.M = j;
        this.N = j2;
    }

    public static boolean a(nb2 nb2Var, float f, int i) {
        float r = nb2Var.getPhotoImage().r() + nb2Var.getY();
        return r > f && r < ((float) i);
    }

    public static int f() {
        float min;
        float f;
        if (pm.S1()) {
            min = pm.S0();
            f = 0.4f;
        } else {
            Point point = pm.q;
            min = Math.min(point.x, point.y);
            f = 0.5f;
        }
        return (int) ((((int) (min * f)) * 2.0f) / pm.p);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002d, code lost:
    
        if (r8.charAt(r3) <= 57343) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0047, code lost:
    
        if (r8.charAt(r3) != 9794) goto L23;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.lang.CharSequence] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String p(String str) {
        if (str == null) {
            return null;
        }
        int length = str.length();
        int i = 0;
        String str2 = str;
        while (i < length) {
            if (i < length - 1) {
                if (str2.charAt(i) == 55356) {
                    int i2 = i + 1;
                    if (str2.charAt(i2) >= 57339) {
                    }
                }
                if (str2.charAt(i) == 8205) {
                    int i3 = i + 1;
                    if (str2.charAt(i3) != 9792) {
                    }
                    length -= 2;
                    str2 = TextUtils.concat(str2.subSequence(0, i), str2.subSequence(i + 2, str2.length()));
                    i--;
                    i++;
                    str2 = str2;
                }
            }
            if (str2.charAt(i) == 65039) {
                length--;
                str2 = TextUtils.concat(str2.subSequence(0, i), str2.subSequence(i + 1, str2.length()));
                i--;
                i++;
                str2 = str2;
            } else {
                i++;
                str2 = str2;
            }
        }
        return str2.toString();
    }

    public final void b() {
        if (this.d) {
            return;
        }
        jpd r0 = ut6.e0(this.b).r0("EmojiAnimations");
        this.c = r0;
        if (r0 == null) {
            r0 = ut6.e0(this.b).p0("EmojiAnimations");
            this.c = r0;
        }
        if (r0 == null) {
            ut6.e0(this.b).f1("EmojiAnimations", false, true);
        }
        if (this.c != null) {
            HashMap hashMap = new HashMap();
            for (int i = 0; i < this.c.documents.size(); i++) {
                hashMap.put(Long.valueOf(this.c.documents.get(i).id), this.c.documents.get(i));
            }
            for (int i2 = 0; i2 < this.c.packs.size(); i2++) {
                tzc tzcVar = this.c.packs.get(i2);
                if (!Q.contains(tzcVar.emoticon) && tzcVar.documents.size() > 0) {
                    String str = tzcVar.emoticon;
                    HashSet hashSet = P;
                    hashSet.add(str);
                    ArrayList arrayList = new ArrayList();
                    String str2 = tzcVar.emoticon;
                    HashMap hashMap2 = this.e;
                    hashMap2.put(str2, arrayList);
                    for (int i3 = 0; i3 < tzcVar.documents.size(); i3++) {
                        arrayList.add((dsb) hashMap.get(tzcVar.documents.get(i3)));
                    }
                    if (tzcVar.emoticon.equals("❤")) {
                        String[] strArr = {"🧡", "💛", "💚", "💙", "💜", "🖤", "🤍", "🤎"};
                        for (int i4 = 0; i4 < 8; i4++) {
                            String str3 = strArr[i4];
                            hashSet.add(str3);
                            hashMap2.put(str3, arrayList);
                        }
                    }
                }
            }
            this.d = true;
        }
    }

    public final void c() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.J;
            if (i >= arrayList.size()) {
                arrayList.clear();
                return;
            }
            ((ow3) arrayList.get(i)).r.J();
            if (((ow3) arrayList.get(i)).j != null) {
                ((ow3) arrayList.get(i)).j.d(this.K);
            }
            i++;
        }
    }

    public final boolean d(String str, int i, dsb dsbVar, n57 n57Var, int i2, boolean z, boolean z2, float f, float f2, boolean z3) {
        Random random;
        long j;
        dsb dsbVar2;
        int abs;
        hbd K1;
        boolean z4;
        mw3 mw3Var;
        int i3 = i2;
        boolean z5 = n57Var != null && n57Var.j4();
        boolean z6 = (n57Var == null || n57Var.Q0() == null) ? false : true;
        if (z6 || z5 || P.contains(str)) {
            ArrayList arrayList = (ArrayList) this.e.get(str);
            if (z6 || ((arrayList != null && !arrayList.isEmpty()) || z5)) {
                int i4 = 0;
                int i5 = 0;
                int i6 = 0;
                while (true) {
                    ArrayList arrayList2 = this.J;
                    if (i4 >= arrayList2.size()) {
                        if (z && z5 && i5 > 0) {
                            w31 w31Var = w31.x;
                            if (w31Var != null && w31Var.b == n57Var.j1()) {
                                return false;
                            }
                            a5c o1 = n57.o1(n57Var.k);
                            jpd r0 = o1.short_name != null ? ut6.e0(this.b).r0(o1.short_name) : null;
                            if (r0 == null) {
                                r0 = ut6.e0(this.b).q0(o1.id);
                            }
                            if (r0 != null) {
                                o(r0, n57Var);
                                return false;
                            }
                            lce lceVar = new lce();
                            lceVar.stickerset = o1;
                            ConnectionsManager.getInstance(this.b).sendRequest(lceVar, new ym(this, n57Var, (byte) 29));
                            return false;
                        }
                        if (i5 >= 4) {
                            return false;
                        }
                        Random random2 = this.h;
                        if (z6) {
                            sfb Q0 = n57Var.Q0();
                            gld G0 = rd7.w1(this.b).G0();
                            if (G0 == null) {
                                return false;
                            }
                            j = 0;
                            long j2 = Q0.effect_animation_id;
                            if (j2 == 0) {
                                j2 = Q0.effect_sticker_id;
                            }
                            random = random2;
                            int i7 = 0;
                            while (true) {
                                if (i7 >= G0.documents.size()) {
                                    dsbVar2 = null;
                                    break;
                                }
                                dsbVar2 = G0.documents.get(i7);
                                long j3 = j2;
                                if (dsbVar2 != null && dsbVar2.id == j3) {
                                    break;
                                }
                                i7++;
                                j2 = j3;
                            }
                            if (dsbVar2 == null) {
                                return false;
                            }
                            if (Q0.effect_sticker_id != 0) {
                                K1 = n57.K1(dsbVar2);
                                z5 = K1 != null;
                            }
                            K1 = null;
                        } else {
                            random = random2;
                            j = 0;
                            if (z5) {
                                dsbVar2 = n57Var.I0();
                                K1 = n57.K1(n57Var.I0());
                            } else {
                                if (n57Var == null || !n57Var.R2()) {
                                    if (i3 < 0 || i3 > arrayList.size() - 1) {
                                        i3 = Math.abs(random.nextInt()) % arrayList.size();
                                    }
                                    dsbVar2 = (dsb) arrayList.get(i3);
                                } else {
                                    if (i3 < 0 || i3 > arrayList.size() - 1) {
                                        ArrayList arrayList3 = new ArrayList();
                                        for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                            dsb dsbVar3 = (dsb) arrayList.get(i8);
                                            if (dsbVar3 != null) {
                                                HashMap hashMap = this.O;
                                                Boolean bool = hashMap != null ? (Boolean) hashMap.get(Long.valueOf(dsbVar3.id)) : null;
                                                if (bool != null && bool.booleanValue()) {
                                                    arrayList3.add(Integer.valueOf(i8));
                                                }
                                            }
                                        }
                                        abs = arrayList3.isEmpty() ? Math.abs(random.nextInt()) % arrayList.size() : ((Integer) arrayList3.get(Math.abs(random.nextInt()) % arrayList3.size())).intValue();
                                    } else {
                                        abs = i3;
                                    }
                                    dsbVar2 = (dsb) arrayList.get(abs);
                                    i3 = abs;
                                }
                                K1 = null;
                            }
                        }
                        if (dsbVar2 == null && K1 == null) {
                            return false;
                        }
                        ow3 ow3Var = new ow3();
                        ow3Var.h = z5;
                        ow3Var.i = z6;
                        if (!z6) {
                            ow3Var.f = ((random.nextInt() % 101) / 100.0f) * (f / 4.0f);
                            ow3Var.g = ((random.nextInt() % 101) / 100.0f) * (f2 / 4.0f);
                        }
                        ow3Var.p = i;
                        ow3Var.q = dsbVar2;
                        ow3Var.m = z3;
                        ImageReceiver imageReceiver = ow3Var.r;
                        imageReceiver.x0 = true;
                        imageReceiver.w0 = z;
                        if (yda.o() > 1) {
                            boolean z7 = i21.a;
                            z4 = false;
                        } else {
                            z4 = true;
                        }
                        int i9 = i3;
                        HashMap hashMap2 = this.f;
                        boolean z8 = z5;
                        if (K1 == null) {
                            int f3 = f();
                            boolean z9 = z4;
                            Integer num = (Integer) hashMap2.get(Long.valueOf(dsbVar2.id));
                            int intValue = (num == null ? 0 : num.intValue()) + 1;
                            hashMap2.put(Long.valueOf(dsbVar2.id), Integer.valueOf(intValue));
                            vo5 b = vo5.b(dsbVar2);
                            StringBuilder sb = new StringBuilder();
                            sb.append(intValue);
                            sb.append("_");
                            imageReceiver.y1 = dja.k(sb, ow3Var.p, "_");
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(f3);
                            sb2.append("_");
                            sb2.append(f3);
                            sb2.append(z9 ? "_pcache" : "");
                            ow3Var.r.b0(b, sb2.toString(), null, "tgs", this.c, 1);
                            imageReceiver.k1 = new mi4(this, ow3Var, z, n57Var);
                            if (imageReceiver.x() != null) {
                                imageReceiver.x().J(0, false, true);
                            }
                        } else {
                            boolean z10 = z4;
                            int f4 = f();
                            if (i6 > 0) {
                                Integer num2 = (Integer) hashMap2.get(Long.valueOf(dsbVar2.id));
                                int intValue2 = num2 == null ? 0 : num2.intValue();
                                hashMap2.put(Long.valueOf(dsbVar2.id), Integer.valueOf((intValue2 + 1) % 4));
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append(intValue2);
                                sb3.append("_");
                                imageReceiver.y1 = dja.k(sb3, ow3Var.p, "_");
                            }
                            ow3Var.q = dsbVar2;
                            vo5 d = vo5.d(K1, dsbVar2);
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append(f4);
                            sb4.append("_");
                            sb4.append(f4);
                            sb4.append(z10 ? "_pcache" : "");
                            ow3Var.r.b0(d, sb4.toString(), null, "tgs", this.c, 1);
                        }
                        imageReceiver.k0(ConnectionsManager.DEFAULT_DATACENTER_ID);
                        imageReceiver.L(0);
                        if (imageReceiver.x() != null) {
                            if (ow3Var.h) {
                                imageReceiver.x().J(0, false, true);
                            }
                            imageReceiver.x().start();
                        }
                        arrayList2.add(ow3Var);
                        imageReceiver.H();
                        FrameLayout frameLayout = this.K;
                        imageReceiver.n0(frameLayout);
                        frameLayout.invalidate();
                        if (z && !z8 && yhf.h(this.b).n != this.M) {
                            int i10 = this.r;
                            if (i10 != 0 && i10 != i && (mw3Var = this.H) != null) {
                                pm.r(mw3Var);
                                this.H.run();
                            }
                            this.r = i;
                            this.w = str;
                            long j4 = this.s;
                            ArrayList arrayList4 = this.y;
                            ArrayList arrayList5 = this.x;
                            if (j4 == j) {
                                this.s = System.currentTimeMillis();
                                arrayList5.clear();
                                arrayList4.clear();
                                arrayList5.add(Long.valueOf(j));
                                arrayList4.add(Integer.valueOf(i9));
                            } else {
                                arrayList5.add(Long.valueOf(System.currentTimeMillis() - this.s));
                                arrayList4.add(Integer.valueOf(i9));
                            }
                            mw3 mw3Var2 = this.H;
                            if (mw3Var2 != null) {
                                pm.r(mw3Var2);
                                this.H = null;
                            }
                            mw3 mw3Var3 = new mw3((Object) this, (byte) 0);
                            this.H = mw3Var3;
                            pm.i3(mw3Var3, 500L);
                        }
                        if (!z2) {
                            return true;
                        }
                        rd7.w1(this.b).U4(11, 0, this.M, this.N, str);
                        return true;
                    }
                    if (((ow3) arrayList2.get(i4)).p == i) {
                        i5++;
                        if (!z6 && (((ow3) arrayList2.get(i4)).r.x() == null || ((ow3) arrayList2.get(i4)).r.x().u())) {
                            return false;
                        }
                    }
                    if (((ow3) arrayList2.get(i4)).q != null && dsbVar != null && ((ow3) arrayList2.get(i4)).q.id == dsbVar.id) {
                        i6++;
                    }
                    i4++;
                }
            }
        }
        return false;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Integer H1;
        if (i == jq7.A0) {
            if ("EmojiAnimations".equals((String) objArr[0])) {
                b();
                return;
            }
            return;
        }
        int i3 = jq7.c5;
        long j = this.M;
        if (i != i3) {
            if (i == 2 && (H1 = rd7.w1(this.b).H1(j, this.N)) != null && H1.intValue() == 5) {
                qt4 qt4Var = this.I;
                if (qt4Var != null) {
                    pm.r(qt4Var);
                }
                this.I = null;
                return;
            }
            return;
        }
        if (this.a != null) {
            long longValue = ((Long) objArr[0]).longValue();
            quc qucVar = (quc) objArr[1];
            if (longValue == j && P.contains(qucVar.emoticon)) {
                int i4 = qucVar.msg_id;
                String str = qucVar.interaction.data;
                if (str != null) {
                    try {
                        JSONArray jSONArray = y8i.c(str).getJSONArray("a");
                        for (int i5 = 0; i5 < jSONArray.length(); i5++) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i5);
                            pm.i3(new nw3(this, i4, jSONObject.optInt("i", 1) - 1), (long) (jSONObject.optDouble("t", 0.0d) * 1000.0d));
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
            }
        }
    }

    public final void e(Canvas canvas) {
        ArrayList arrayList;
        float f;
        float f2;
        n57 n57Var;
        ImageReceiver imageReceiver;
        if (this.J.isEmpty()) {
            return;
        }
        int i = 0;
        while (true) {
            int size = this.J.size();
            arrayList = this.J;
            if (i >= size) {
                break;
            }
            ow3 ow3Var = (ow3) arrayList.get(i);
            if (this.a != null) {
                ow3Var.c = false;
                int i2 = 0;
                while (true) {
                    if (i2 >= this.L.getChildCount()) {
                        f = 3.0f;
                        f2 = 0.0f;
                        break;
                    }
                    View childAt = this.L.getChildAt(i2);
                    if (childAt instanceof nb2) {
                        nb2 nb2Var = (nb2) childAt;
                        n57Var = nb2Var.getMessageObject();
                        imageReceiver = nb2Var.getPhotoImage();
                    } else if (childAt instanceof pl1) {
                        pl1 pl1Var = (pl1) childAt;
                        n57Var = pl1Var.getMessageObject();
                        imageReceiver = pl1Var.getPhotoImage();
                    } else {
                        n57Var = null;
                        imageReceiver = null;
                    }
                    if (n57Var == null || n57Var.j1() != ow3Var.p) {
                        i2++;
                    } else {
                        ow3Var.c = true;
                        float x = childAt.getX() + this.L.getX();
                        float y = childAt.getY() + this.L.getY();
                        f2 = childAt.getY();
                        float f3 = imageReceiver.Q0;
                        ow3Var.d = f3;
                        f = 3.0f;
                        ow3Var.e = imageReceiver.R0;
                        if (ow3Var.i && (childAt instanceof nb2)) {
                            nb2 nb2Var2 = (nb2) childAt;
                            float f4 = (f() * pm.p) / 1.3f;
                            float f5 = f4 / 3.0f;
                            ow3Var.d = f5;
                            ow3Var.e = f5;
                            float timeX = nb2Var2.getTimeX() + x;
                            float f6 = f4 / 2.0f;
                            ow3Var.a = Utilities.i(timeX - f6, pm.q.x - f4, 0.0f);
                            ow3Var.b = (nb2Var2.getTimeY() + y) - f6;
                        } else {
                            boolean z = ow3Var.h;
                            float f7 = x + imageReceiver.O0;
                            if (z) {
                                ow3Var.a = f7;
                                ow3Var.b = y + imageReceiver.P0;
                            } else {
                                float f8 = y + imageReceiver.P0;
                                float M = ow3Var.m ? ((-f3) * 2.0f) + pm.M(24.0f) + f7 : (-pm.M(24.0f)) + f7;
                                float f9 = f8 - imageReceiver.Q0;
                                ow3Var.a = M;
                                ow3Var.b = f9;
                            }
                        }
                    }
                }
                if (!ow3Var.c || ow3Var.e + f2 < this.a.Y9 || f2 > this.L.getMeasuredHeight() - this.a.kb) {
                    ow3Var.n = true;
                }
                if (ow3Var.h) {
                    float f10 = ow3Var.e / 2.0f;
                    boolean z2 = ((float) this.L.getMeasuredHeight()) - f2 <= f10;
                    boolean z3 = (f2 - this.a.Y9) + f10 <= 0.0f;
                    if (z2 || z3) {
                        ow3Var.n = true;
                    }
                }
                if (ow3Var.n) {
                    float f11 = ow3Var.o;
                    if (f11 != 1.0f) {
                        float i3 = Utilities.i(f11 + 0.10666667f, 1.0f, 0.0f);
                        ow3Var.o = i3;
                        ow3Var.r.setAlpha(1.0f - i3);
                        this.a.q1.invalidate();
                    }
                }
            } else {
                f = 3.0f;
                g(ow3Var);
            }
            boolean z4 = !ow3Var.l && ow3Var.n;
            if (!z4) {
                if (!ow3Var.h || ow3Var.i) {
                    gn gnVar = ow3Var.j;
                    if (gnVar != null) {
                        float f12 = ow3Var.a + ow3Var.f;
                        float f13 = ow3Var.b + ow3Var.g;
                        float f14 = ow3Var.d * f;
                        gnVar.e((int) f12, (int) f13, (int) (f12 + f14), (int) (f13 + f14));
                        ow3Var.j.b(canvas);
                    } else {
                        ImageReceiver imageReceiver2 = ow3Var.r;
                        float f15 = ow3Var.a + ow3Var.f;
                        float f16 = ow3Var.b + ow3Var.g;
                        float f17 = ow3Var.d * f;
                        imageReceiver2.g0(f15, f16, f17, f17);
                        if (ow3Var.m) {
                            ow3Var.r.g(canvas);
                        } else {
                            canvas.save();
                            canvas.scale(-1.0f, 1.0f, ow3Var.r.q(), ow3Var.r.r());
                            ow3Var.r.g(canvas);
                            canvas.restore();
                        }
                    }
                } else {
                    float f18 = ow3Var.e;
                    float f19 = 1.49926f * f18;
                    float f20 = 0.0546875f * f19;
                    float f21 = (((f18 / 2.0f) + ow3Var.b) - (f19 / 2.0f)) - (0.00279f * f19);
                    boolean z5 = ow3Var.m;
                    ImageReceiver imageReceiver3 = ow3Var.r;
                    float f22 = ow3Var.a;
                    if (z5) {
                        imageReceiver3.g0(((f22 + ow3Var.d) - f19) + f20, f21, f19, f19);
                    } else {
                        imageReceiver3.g0(f22 - f20, f21, f19, f19);
                    }
                    if (ow3Var.m) {
                        ow3Var.r.g(canvas);
                    } else {
                        canvas.save();
                        canvas.scale(-1.0f, 1.0f, ow3Var.r.q(), ow3Var.r.r());
                        ow3Var.r.g(canvas);
                        canvas.restore();
                    }
                }
            }
            gn gnVar2 = ow3Var.j;
            boolean c = gnVar2 != null ? gnVar2.c() : ow3Var.l && ow3Var.r.x() != null && ow3Var.r.x().e0 >= ow3Var.r.x().e[0] + (-2);
            if (ow3Var.o == 1.0f || c || z4) {
                ow3 ow3Var2 = (ow3) this.J.remove(i);
                if (ow3Var.h && ow3Var.r.x() != null) {
                    ow3Var2.r.x().J(0, true, true);
                }
                ow3Var2.r.J();
                gn gnVar3 = ow3Var2.j;
                if (gnVar3 != null) {
                    gnVar3.d(this.K);
                }
                i--;
            } else if (ow3Var.r.x() != null && ow3Var.r.x().m0) {
                ow3Var.l = true;
            } else if (ow3Var.r.x() != null && !ow3Var.r.x().m0) {
                ow3Var.r.x().J(0, true, false);
                ow3Var.r.x().start();
            }
            i++;
        }
        if (arrayList.isEmpty()) {
            h();
        }
        this.K.invalidate();
    }

    public final void i() {
        this.n = true;
        b();
        jq7.f(this.b).b(this, jq7.A0);
        jq7.f(this.b).b(this, jq7.c5);
        jq7.f(this.b).b(this, 2);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.J;
            if (i >= arrayList.size()) {
                return;
            }
            ((ow3) arrayList.get(i)).r.H();
            if (((ow3) arrayList.get(i)).j != null) {
                ((ow3) arrayList.get(i)).j.f(this.K);
            }
            i++;
        }
    }

    public final void j() {
        int i = 0;
        this.n = false;
        jq7.f(this.b).n(this, jq7.A0);
        jq7.f(this.b).n(this, jq7.c5);
        jq7.f(this.b).n(this, 2);
        while (true) {
            ArrayList arrayList = this.J;
            if (i >= arrayList.size()) {
                arrayList.clear();
                return;
            }
            ((ow3) arrayList.get(i)).r.J();
            if (((ow3) arrayList.get(i)).j != null) {
                ((ow3) arrayList.get(i)).j.d(this.K);
            }
            i++;
        }
    }

    public final void k(nb2 nb2Var, ku1 ku1Var, boolean z) {
        if (ku1Var.B() || nb2Var.getMessageObject() == null || nb2Var.getMessageObject().j1() < 0) {
            return;
        }
        if (nb2Var.getMessageObject().j4() || ku1Var.f != null) {
            boolean z2 = false;
            boolean n = n(nb2Var, -1, z, false);
            if (z && n) {
                String d2 = nb2Var.getMessageObject().d2();
                if (!cy3.a(d2) && !"🍑".equals(d2) && !"⚰".equals(d2) && !nb2Var.getMessageObject().j4() && !nb2Var.getMessageObject().R2()) {
                    try {
                        nb2Var.performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                }
            }
            if (nb2Var.getMessageObject().j4() || nb2Var.getEffect() != null || (!z && nb2Var.getMessageObject().o != null)) {
                nb2Var.getMessageObject().R = false;
                nb2Var.getMessageObject().k.premiumEffectWasPlayed = true;
                ku1Var.getMessagesStorage().e2(this.M, nb2Var.getMessageObject().k);
                return;
            }
            Integer H1 = rd7.w1(this.b).H1(this.M, this.N);
            if ((H1 == null || H1.intValue() != 5) && this.I == null && n) {
                w31 w31Var = w31.x;
                if ((w31Var == null || !w31Var.m) && yda.Z0 > 0 && yhf.h(this.b).e() != ku1Var.f.id) {
                    yda.Z0--;
                    a.b.getSharedPreferences("mainconfig", 0).edit().putInt("emojiInteractionsHintCount", yda.Z0).apply();
                    f1b f1bVar = new f1b(ku1Var.getParentActivity(), null, 1, -1, nb2Var.getMessageObject().R2() ? nb2Var.getMessageObject().I0() : ut6.e0(this.b).W(nb2Var.getMessageObject().d2()), ku1Var.getResourceProvider());
                    f1bVar.c.setVisibility(8);
                    f1bVar.b.setText(lw3.m(pm.X2(md6.a0("EmojiInteractionTapHint", null, 2131751100, ku1Var.f.first_name)), f1bVar.b.getPaint().getFontMetricsInt(), false, null, 0));
                    f1bVar.b.setTypeface(null);
                    f1bVar.b.setMaxLines(3);
                    f1bVar.b.setSingleLine(false);
                    qt4 qt4Var = new qt4((Object) this, (Object) w31.g(ku1Var, f1bVar, 2750), z2, (byte) 7);
                    this.I = qt4Var;
                    pm.i3(qt4Var, 1500L);
                }
            }
        }
    }

    public final void l(nb2 nb2Var) {
        ArrayList arrayList;
        n57 messageObject = nb2Var.getMessageObject();
        if (messageObject.j4()) {
            return;
        }
        String d2 = messageObject.d2();
        if (d2 == null) {
            d2 = messageObject.k.message;
        }
        String p = p(d2);
        if (!P.contains(p) || (arrayList = (ArrayList) this.e.get(p)) == null || arrayList.isEmpty()) {
            return;
        }
        int min = Math.min(1, arrayList.size());
        for (int i = 0; i < min; i++) {
            m((dsb) arrayList.get(i));
        }
    }

    public final void m(dsb dsbVar) {
        if (dsbVar != null) {
            HashMap hashMap = this.O;
            if (hashMap == null || !hashMap.containsKey(Long.valueOf(dsbVar.id))) {
                HashMap hashMap2 = this.O;
                if (hashMap2 == null) {
                    hashMap2 = new HashMap();
                    this.O = hashMap2;
                }
                hashMap2.put(Long.valueOf(dsbVar.id), Boolean.TRUE);
                ut6.e0(this.b).o1(vo5.b(dsbVar), 2);
            }
        }
    }

    public final boolean n(nb2 nb2Var, int i, boolean z, boolean z2) {
        if (nb2Var == null || this.J.size() > 12) {
            return false;
        }
        n57 messageObject = nb2Var.getMessageObject();
        if (nb2Var.getEffect() == null && !nb2Var.getPhotoImage().D()) {
            return false;
        }
        String d2 = messageObject.d2();
        if (d2 == null) {
            d2 = messageObject.k.message;
        }
        if (nb2Var.getEffect() == null && d2 == null) {
            return false;
        }
        float f = nb2Var.getPhotoImage().R0;
        float f2 = nb2Var.getPhotoImage().Q0;
        if (nb2Var.getEffect() != null || (f > 0.0f && f2 > 0.0f)) {
            return d(p(d2), nb2Var.getMessageObject().j1(), nb2Var.getMessageObject().I0(), messageObject, i, z, z2, f2, f, nb2Var.getMessageObject().c4());
        }
        return false;
    }

    public final void o(jpd jpdVar, n57 n57Var) {
        ku1 ku1Var = this.a;
        if (ku1Var == null || rd7.w1(this.b).R3() || ku1Var.getParentActivity() == null) {
            return;
        }
        f1b f1bVar = new f1b(this.K.getContext(), null, 1, -1, n57Var.I0(), ku1Var.getResourceProvider());
        f1bVar.b.setText(jpdVar.set.title);
        f1bVar.c.setText(md6.M0(2131746481, null));
        u31 u31Var = new u31(ku1Var.getResourceProvider(), ku1Var.getParentActivity(), true);
        f1bVar.setButton(u31Var);
        u31Var.b = new fe3(this, n57Var, (byte) 29);
        u31Var.e(md6.M0(2131742910, null));
        w31 g = w31.g(ku1Var, f1bVar, 2750);
        g.b = n57Var.j1();
        g.j();
    }

    public void h() {
    }

    public void g(ow3 ow3Var) {
    }

    public pw3(int i, FrameLayout frameLayout) {
        this.K = frameLayout;
        this.b = i;
    }
}
