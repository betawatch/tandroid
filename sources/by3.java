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
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class by3 implements ss7 {
    public static final HashSet P = new HashSet();
    public static final HashSet Q;
    public xx3 H;
    public kv4 I;
    public final FrameLayout K;
    public final jr1 L;
    public final long M;
    public final long N;
    public HashMap O;
    public final wu1 a;
    public int b;
    public dpd c;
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

    public by3(wu1 wu1Var, FrameLayout frameLayout, jr1 jr1Var, int i, long j, long j2) {
        this.a = wu1Var;
        this.K = frameLayout;
        this.L = jr1Var;
        this.b = i;
        this.M = j;
        this.N = j2;
    }

    public static boolean a(hc2 hc2Var, float f, int i) {
        float r = hc2Var.getPhotoImage().r() + hc2Var.getY();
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
        dpd r0 = cw6.e0(this.b).r0("EmojiAnimations");
        this.c = r0;
        if (r0 == null) {
            r0 = cw6.e0(this.b).p0("EmojiAnimations");
            this.c = r0;
        }
        if (r0 == null) {
            cw6.e0(this.b).f1("EmojiAnimations", false, true);
        }
        if (this.c != null) {
            HashMap hashMap = new HashMap();
            for (int i = 0; i < this.c.documents.size(); i++) {
                hashMap.put(Long.valueOf(this.c.documents.get(i).id), this.c.documents.get(i));
            }
            for (int i2 = 0; i2 < this.c.packs.size(); i2++) {
                qzc qzcVar = this.c.packs.get(i2);
                if (!Q.contains(qzcVar.emoticon) && qzcVar.documents.size() > 0) {
                    String str = qzcVar.emoticon;
                    HashSet hashSet = P;
                    hashSet.add(str);
                    ArrayList arrayList = new ArrayList();
                    String str2 = qzcVar.emoticon;
                    HashMap hashMap2 = this.e;
                    hashMap2.put(str2, arrayList);
                    for (int i3 = 0; i3 < qzcVar.documents.size(); i3++) {
                        arrayList.add((TLRPC.Document) hashMap.get(qzcVar.documents.get(i3)));
                    }
                    if (qzcVar.emoticon.equals("❤")) {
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
            ((ay3) arrayList.get(i)).r.J();
            if (((ay3) arrayList.get(i)).j != null) {
                ((ay3) arrayList.get(i)).j.d(this.K);
            }
            i++;
        }
    }

    public final boolean d(String str, int i, TLRPC.Document document, z77 z77Var, int i2, boolean z, boolean z2, float f, float f2, boolean z3) {
        Random random;
        long j;
        TLRPC.Document document2;
        int abs;
        dbd K1;
        boolean z4;
        xx3 xx3Var;
        int i3 = i2;
        boolean z5 = z77Var != null && z77Var.j4();
        boolean z6 = (z77Var == null || z77Var.Q0() == null) ? false : true;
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
                            c41 c41Var = c41.x;
                            if (c41Var != null && c41Var.b == z77Var.j1()) {
                                return false;
                            }
                            q6c n1 = z77.n1(z77Var.k);
                            dpd r0 = n1.short_name != null ? cw6.e0(this.b).r0(n1.short_name) : null;
                            if (r0 == null) {
                                r0 = cw6.e0(this.b).q0(n1.id);
                            }
                            if (r0 != null) {
                                o(r0, z77Var);
                                return false;
                            }
                            fce fceVar = new fce();
                            fceVar.stickerset = n1;
                            ConnectionsManager.getInstance(this.b).sendRequest(fceVar, new ym(this, z77Var, (byte) 29));
                            return false;
                        }
                        if (i5 >= 4) {
                            return false;
                        }
                        Random random2 = this.h;
                        if (z6) {
                            alb Q0 = z77Var.Q0();
                            cld G0 = gg7.w1(this.b).G0();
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
                                    document2 = null;
                                    break;
                                }
                                document2 = G0.documents.get(i7);
                                long j3 = j2;
                                if (document2 != null && document2.id == j3) {
                                    break;
                                }
                                i7++;
                                j2 = j3;
                            }
                            if (document2 == null) {
                                return false;
                            }
                            if (Q0.effect_sticker_id != 0) {
                                K1 = z77.K1(document2);
                                z5 = K1 != null;
                            }
                            K1 = null;
                        } else {
                            random = random2;
                            j = 0;
                            if (z5) {
                                document2 = z77Var.I0();
                                K1 = z77.K1(z77Var.I0());
                            } else {
                                if (z77Var == null || !z77Var.R2()) {
                                    if (i3 < 0 || i3 > arrayList.size() - 1) {
                                        i3 = Math.abs(random.nextInt()) % arrayList.size();
                                    }
                                    document2 = (TLRPC.Document) arrayList.get(i3);
                                } else {
                                    if (i3 < 0 || i3 > arrayList.size() - 1) {
                                        ArrayList arrayList3 = new ArrayList();
                                        for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                            TLRPC.Document document3 = (TLRPC.Document) arrayList.get(i8);
                                            if (document3 != null) {
                                                HashMap hashMap = this.O;
                                                Boolean bool = hashMap != null ? (Boolean) hashMap.get(Long.valueOf(document3.id)) : null;
                                                if (bool != null && bool.booleanValue()) {
                                                    arrayList3.add(Integer.valueOf(i8));
                                                }
                                            }
                                        }
                                        abs = arrayList3.isEmpty() ? Math.abs(random.nextInt()) % arrayList.size() : ((Integer) arrayList3.get(Math.abs(random.nextInt()) % arrayList3.size())).intValue();
                                    } else {
                                        abs = i3;
                                    }
                                    document2 = (TLRPC.Document) arrayList.get(abs);
                                    i3 = abs;
                                }
                                K1 = null;
                            }
                        }
                        if (document2 == null && K1 == null) {
                            return false;
                        }
                        ay3 ay3Var = new ay3();
                        ay3Var.h = z5;
                        ay3Var.i = z6;
                        if (!z6) {
                            ay3Var.f = ((random.nextInt() % 101) / 100.0f) * (f / 4.0f);
                            ay3Var.g = ((random.nextInt() % 101) / 100.0f) * (f2 / 4.0f);
                        }
                        ay3Var.p = i;
                        ay3Var.q = document2;
                        ay3Var.m = z3;
                        ImageReceiver imageReceiver = ay3Var.r;
                        imageReceiver.x0 = true;
                        imageReceiver.w0 = z;
                        if (oia.o() > 1) {
                            boolean z7 = n21.a;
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
                            Integer num = (Integer) hashMap2.get(Long.valueOf(document2.id));
                            int intValue = (num == null ? 0 : num.intValue()) + 1;
                            hashMap2.put(Long.valueOf(document2.id), Integer.valueOf(intValue));
                            tq5 c = tq5.c(document2);
                            StringBuilder sb = new StringBuilder();
                            sb.append(intValue);
                            sb.append("_");
                            imageReceiver.y1 = loa.l(sb, ay3Var.p, "_");
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(f3);
                            sb2.append("_");
                            sb2.append(f3);
                            sb2.append(z9 ? "_pcache" : "");
                            ay3Var.r.b0(c, sb2.toString(), null, "tgs", this.c, 1);
                            imageReceiver.k1 = new zx3(this, ay3Var, z, z77Var);
                            if (imageReceiver.x() != null) {
                                imageReceiver.x().J(0, false, true);
                            }
                        } else {
                            boolean z10 = z4;
                            int f4 = f();
                            if (i6 > 0) {
                                Integer num2 = (Integer) hashMap2.get(Long.valueOf(document2.id));
                                int intValue2 = num2 == null ? 0 : num2.intValue();
                                hashMap2.put(Long.valueOf(document2.id), Integer.valueOf((intValue2 + 1) % 4));
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append(intValue2);
                                sb3.append("_");
                                imageReceiver.y1 = loa.l(sb3, ay3Var.p, "_");
                            }
                            ay3Var.q = document2;
                            tq5 b = tq5.b(K1, document2);
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append(f4);
                            sb4.append("_");
                            sb4.append(f4);
                            sb4.append(z10 ? "_pcache" : "");
                            ay3Var.r.b0(b, sb4.toString(), null, "tgs", this.c, 1);
                        }
                        imageReceiver.k0(ConnectionsManager.DEFAULT_DATACENTER_ID);
                        imageReceiver.L(0);
                        if (imageReceiver.x() != null) {
                            if (ay3Var.h) {
                                imageReceiver.x().J(0, false, true);
                            }
                            imageReceiver.x().start();
                        }
                        arrayList2.add(ay3Var);
                        imageReceiver.H();
                        FrameLayout frameLayout = this.K;
                        imageReceiver.n0(frameLayout);
                        frameLayout.invalidate();
                        if (z && !z8 && zhf.h(this.b).n != this.M) {
                            int i10 = this.r;
                            if (i10 != 0 && i10 != i && (xx3Var = this.H) != null) {
                                pm.r(xx3Var);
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
                            xx3 xx3Var2 = this.H;
                            if (xx3Var2 != null) {
                                pm.r(xx3Var2);
                                this.H = null;
                            }
                            xx3 xx3Var3 = new xx3((Object) this, (byte) 0);
                            this.H = xx3Var3;
                            pm.i3(xx3Var3, 500L);
                        }
                        if (!z2) {
                            return true;
                        }
                        gg7.w1(this.b).U4(11, 0, this.M, this.N, str);
                        return true;
                    }
                    if (((ay3) arrayList2.get(i4)).p == i) {
                        i5++;
                        if (!z6 && (((ay3) arrayList2.get(i4)).r.x() == null || ((ay3) arrayList2.get(i4)).r.x().u())) {
                            return false;
                        }
                    }
                    if (((ay3) arrayList2.get(i4)).q != null && document != null && ((ay3) arrayList2.get(i4)).q.id == document.id) {
                        i6++;
                    }
                    i4++;
                }
            }
        }
        return false;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Integer H1;
        if (i == ws7.A0) {
            if ("EmojiAnimations".equals((String) objArr[0])) {
                b();
                return;
            }
            return;
        }
        int i3 = ws7.c5;
        long j = this.M;
        if (i != i3) {
            if (i == 2 && (H1 = gg7.w1(this.b).H1(j, this.N)) != null && H1.intValue() == 5) {
                kv4 kv4Var = this.I;
                if (kv4Var != null) {
                    pm.r(kv4Var);
                }
                this.I = null;
                return;
            }
            return;
        }
        if (this.a != null) {
            long longValue = ((Long) objArr[0]).longValue();
            yuc yucVar = (yuc) objArr[1];
            if (longValue == j && P.contains(yucVar.emoticon)) {
                int i4 = yucVar.msg_id;
                String str = yucVar.interaction.data;
                if (str != null) {
                    try {
                        JSONArray jSONArray = l8i.c(str).getJSONArray("a");
                        for (int i5 = 0; i5 < jSONArray.length(); i5++) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i5);
                            pm.i3(new yx3(this, i4, jSONObject.optInt("i", 1) - 1), (long) (jSONObject.optDouble("t", 0.0d) * 1000.0d));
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
        z77 z77Var;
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
            ay3 ay3Var = (ay3) arrayList.get(i);
            if (this.a != null) {
                ay3Var.c = false;
                int i2 = 0;
                while (true) {
                    if (i2 >= this.L.getChildCount()) {
                        f = 3.0f;
                        f2 = 0.0f;
                        break;
                    }
                    View childAt = this.L.getChildAt(i2);
                    if (childAt instanceof hc2) {
                        hc2 hc2Var = (hc2) childAt;
                        z77Var = hc2Var.getMessageObject();
                        imageReceiver = hc2Var.getPhotoImage();
                    } else if (childAt instanceof wl1) {
                        wl1 wl1Var = (wl1) childAt;
                        z77Var = wl1Var.getMessageObject();
                        imageReceiver = wl1Var.getPhotoImage();
                    } else {
                        z77Var = null;
                        imageReceiver = null;
                    }
                    if (z77Var == null || z77Var.j1() != ay3Var.p) {
                        i2++;
                    } else {
                        ay3Var.c = true;
                        float x = childAt.getX() + this.L.getX();
                        float y = childAt.getY() + this.L.getY();
                        f2 = childAt.getY();
                        float f3 = imageReceiver.Q0;
                        ay3Var.d = f3;
                        f = 3.0f;
                        ay3Var.e = imageReceiver.R0;
                        if (ay3Var.i && (childAt instanceof hc2)) {
                            hc2 hc2Var2 = (hc2) childAt;
                            float f4 = (f() * pm.p) / 1.3f;
                            float f5 = f4 / 3.0f;
                            ay3Var.d = f5;
                            ay3Var.e = f5;
                            float timeX = hc2Var2.getTimeX() + x;
                            float f6 = f4 / 2.0f;
                            ay3Var.a = Utilities.i(timeX - f6, pm.q.x - f4, 0.0f);
                            ay3Var.b = (hc2Var2.getTimeY() + y) - f6;
                        } else {
                            boolean z = ay3Var.h;
                            float f7 = x + imageReceiver.O0;
                            if (z) {
                                ay3Var.a = f7;
                                ay3Var.b = y + imageReceiver.P0;
                            } else {
                                float f8 = y + imageReceiver.P0;
                                float M = ay3Var.m ? ((-f3) * 2.0f) + pm.M(24.0f) + f7 : (-pm.M(24.0f)) + f7;
                                float f9 = f8 - imageReceiver.Q0;
                                ay3Var.a = M;
                                ay3Var.b = f9;
                            }
                        }
                    }
                }
                if (!ay3Var.c || ay3Var.e + f2 < this.a.Y9 || f2 > this.L.getMeasuredHeight() - this.a.kb) {
                    ay3Var.n = true;
                }
                if (ay3Var.h) {
                    float f10 = ay3Var.e / 2.0f;
                    boolean z2 = ((float) this.L.getMeasuredHeight()) - f2 <= f10;
                    boolean z3 = (f2 - this.a.Y9) + f10 <= 0.0f;
                    if (z2 || z3) {
                        ay3Var.n = true;
                    }
                }
                if (ay3Var.n) {
                    float f11 = ay3Var.o;
                    if (f11 != 1.0f) {
                        float i3 = Utilities.i(f11 + 0.10666667f, 1.0f, 0.0f);
                        ay3Var.o = i3;
                        ay3Var.r.setAlpha(1.0f - i3);
                        this.a.q1.invalidate();
                    }
                }
            } else {
                f = 3.0f;
                g(ay3Var);
            }
            boolean z4 = !ay3Var.l && ay3Var.n;
            if (!z4) {
                if (!ay3Var.h || ay3Var.i) {
                    gn gnVar = ay3Var.j;
                    if (gnVar != null) {
                        float f12 = ay3Var.a + ay3Var.f;
                        float f13 = ay3Var.b + ay3Var.g;
                        float f14 = ay3Var.d * f;
                        gnVar.e((int) f12, (int) f13, (int) (f12 + f14), (int) (f13 + f14));
                        ay3Var.j.b(canvas);
                    } else {
                        ImageReceiver imageReceiver2 = ay3Var.r;
                        float f15 = ay3Var.a + ay3Var.f;
                        float f16 = ay3Var.b + ay3Var.g;
                        float f17 = ay3Var.d * f;
                        imageReceiver2.g0(f15, f16, f17, f17);
                        if (ay3Var.m) {
                            ay3Var.r.g(canvas);
                        } else {
                            canvas.save();
                            canvas.scale(-1.0f, 1.0f, ay3Var.r.q(), ay3Var.r.r());
                            ay3Var.r.g(canvas);
                            canvas.restore();
                        }
                    }
                } else {
                    float f18 = ay3Var.e;
                    float f19 = 1.49926f * f18;
                    float f20 = 0.0546875f * f19;
                    float f21 = (((f18 / 2.0f) + ay3Var.b) - (f19 / 2.0f)) - (0.00279f * f19);
                    boolean z5 = ay3Var.m;
                    ImageReceiver imageReceiver3 = ay3Var.r;
                    float f22 = ay3Var.a;
                    if (z5) {
                        imageReceiver3.g0(((f22 + ay3Var.d) - f19) + f20, f21, f19, f19);
                    } else {
                        imageReceiver3.g0(f22 - f20, f21, f19, f19);
                    }
                    if (ay3Var.m) {
                        ay3Var.r.g(canvas);
                    } else {
                        canvas.save();
                        canvas.scale(-1.0f, 1.0f, ay3Var.r.q(), ay3Var.r.r());
                        ay3Var.r.g(canvas);
                        canvas.restore();
                    }
                }
            }
            gn gnVar2 = ay3Var.j;
            boolean c = gnVar2 != null ? gnVar2.c() : ay3Var.l && ay3Var.r.x() != null && ay3Var.r.x().e0 >= ay3Var.r.x().e[0] + (-2);
            if (ay3Var.o == 1.0f || c || z4) {
                ay3 ay3Var2 = (ay3) this.J.remove(i);
                if (ay3Var.h && ay3Var.r.x() != null) {
                    ay3Var2.r.x().J(0, true, true);
                }
                ay3Var2.r.J();
                gn gnVar3 = ay3Var2.j;
                if (gnVar3 != null) {
                    gnVar3.d(this.K);
                }
                i--;
            } else if (ay3Var.r.x() != null && ay3Var.r.x().m0) {
                ay3Var.l = true;
            } else if (ay3Var.r.x() != null && !ay3Var.r.x().m0) {
                ay3Var.r.x().J(0, true, false);
                ay3Var.r.x().start();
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
        ws7.f(this.b).b(this, ws7.A0);
        ws7.f(this.b).b(this, ws7.c5);
        ws7.f(this.b).b(this, 2);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.J;
            if (i >= arrayList.size()) {
                return;
            }
            ((ay3) arrayList.get(i)).r.H();
            if (((ay3) arrayList.get(i)).j != null) {
                ((ay3) arrayList.get(i)).j.f(this.K);
            }
            i++;
        }
    }

    public final void j() {
        int i = 0;
        this.n = false;
        ws7.f(this.b).n(this, ws7.A0);
        ws7.f(this.b).n(this, ws7.c5);
        ws7.f(this.b).n(this, 2);
        while (true) {
            ArrayList arrayList = this.J;
            if (i >= arrayList.size()) {
                arrayList.clear();
                return;
            }
            ((ay3) arrayList.get(i)).r.J();
            if (((ay3) arrayList.get(i)).j != null) {
                ((ay3) arrayList.get(i)).j.d(this.K);
            }
            i++;
        }
    }

    public final void k(hc2 hc2Var, wu1 wu1Var, boolean z) {
        if (wu1Var.B() || hc2Var.getMessageObject() == null || hc2Var.getMessageObject().j1() < 0) {
            return;
        }
        if (hc2Var.getMessageObject().j4() || wu1Var.f != null) {
            boolean z2 = false;
            boolean n = n(hc2Var, -1, z, false);
            if (z && n) {
                String d2 = hc2Var.getMessageObject().d2();
                if (!pz3.a(d2) && !"🍑".equals(d2) && !"⚰".equals(d2) && !hc2Var.getMessageObject().j4() && !hc2Var.getMessageObject().R2()) {
                    try {
                        hc2Var.performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                }
            }
            if (hc2Var.getMessageObject().j4() || hc2Var.getEffect() != null || (!z && hc2Var.getMessageObject().o != null)) {
                hc2Var.getMessageObject().R = false;
                hc2Var.getMessageObject().k.premiumEffectWasPlayed = true;
                wu1Var.getMessagesStorage().e2(this.M, hc2Var.getMessageObject().k);
                return;
            }
            Integer H1 = gg7.w1(this.b).H1(this.M, this.N);
            if ((H1 == null || H1.intValue() != 5) && this.I == null && n) {
                c41 c41Var = c41.x;
                if ((c41Var == null || !c41Var.m) && oia.Z0 > 0 && zhf.h(this.b).e() != wu1Var.f.id) {
                    oia.Z0--;
                    a.b.getSharedPreferences("mainconfig", 0).edit().putInt("emojiInteractionsHintCount", oia.Z0).apply();
                    f6b f6bVar = new f6b(wu1Var.getParentActivity(), null, 1, -1, hc2Var.getMessageObject().R2() ? hc2Var.getMessageObject().I0() : cw6.e0(this.b).W(hc2Var.getMessageObject().d2()), wu1Var.getResourceProvider());
                    f6bVar.c.setVisibility(8);
                    f6bVar.b.setText(wx3.m(pm.X2(rf6.a0("EmojiInteractionTapHint", null, 2131751100, wu1Var.f.first_name)), f6bVar.b.getPaint().getFontMetricsInt(), false, null, 0));
                    f6bVar.b.setTypeface(null);
                    f6bVar.b.setMaxLines(3);
                    f6bVar.b.setSingleLine(false);
                    kv4 kv4Var = new kv4((Object) this, (Object) c41.g(wu1Var, f6bVar, 2750), z2, (byte) 7);
                    this.I = kv4Var;
                    pm.i3(kv4Var, 1500L);
                }
            }
        }
    }

    public final void l(hc2 hc2Var) {
        ArrayList arrayList;
        z77 messageObject = hc2Var.getMessageObject();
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
            m((TLRPC.Document) arrayList.get(i));
        }
    }

    public final void m(TLRPC.Document document) {
        if (document != null) {
            HashMap hashMap = this.O;
            if (hashMap == null || !hashMap.containsKey(Long.valueOf(document.id))) {
                HashMap hashMap2 = this.O;
                if (hashMap2 == null) {
                    hashMap2 = new HashMap();
                    this.O = hashMap2;
                }
                hashMap2.put(Long.valueOf(document.id), Boolean.TRUE);
                cw6.e0(this.b).o1(tq5.c(document), 2);
            }
        }
    }

    public final boolean n(hc2 hc2Var, int i, boolean z, boolean z2) {
        if (hc2Var == null || this.J.size() > 12) {
            return false;
        }
        z77 messageObject = hc2Var.getMessageObject();
        if (hc2Var.getEffect() == null && !hc2Var.getPhotoImage().D()) {
            return false;
        }
        String d2 = messageObject.d2();
        if (d2 == null) {
            d2 = messageObject.k.message;
        }
        if (hc2Var.getEffect() == null && d2 == null) {
            return false;
        }
        float f = hc2Var.getPhotoImage().R0;
        float f2 = hc2Var.getPhotoImage().Q0;
        if (hc2Var.getEffect() != null || (f > 0.0f && f2 > 0.0f)) {
            return d(p(d2), hc2Var.getMessageObject().j1(), hc2Var.getMessageObject().I0(), messageObject, i, z, z2, f2, f, hc2Var.getMessageObject().c4());
        }
        return false;
    }

    public final void o(dpd dpdVar, z77 z77Var) {
        wu1 wu1Var = this.a;
        if (wu1Var == null || gg7.w1(this.b).R3() || wu1Var.getParentActivity() == null) {
            return;
        }
        f6b f6bVar = new f6b(this.K.getContext(), null, 1, -1, z77Var.I0(), wu1Var.getResourceProvider());
        f6bVar.b.setText(dpdVar.set.title);
        f6bVar.c.setText(rf6.M0(2131746481, null));
        a41 a41Var = new a41(wu1Var.getResourceProvider(), wu1Var.getParentActivity(), true);
        f6bVar.setButton(a41Var);
        a41Var.b = new jf3(this, z77Var, (byte) 29);
        a41Var.e(rf6.M0(2131742972, null));
        c41 g = c41.g(wu1Var, f6bVar, 2750);
        g.b = z77Var.j1();
        g.j();
    }

    public void h() {
    }

    public void g(ay3 ay3Var) {
    }

    public by3(int i, FrameLayout frameLayout) {
        this.K = frameLayout;
        this.b = i;
    }
}
