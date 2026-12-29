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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class sz3 implements ax7 {
    public static final HashSet P = new HashSet();
    public static final HashSet Q;
    public xy3 H;
    public ay4 I;
    public final FrameLayout K;
    public final es1 L;
    public final long M;
    public final long N;
    public HashMap O;
    public final yv1 a;
    public int b;
    public TLRPC.TL_messages_stickerSet c;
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

    public sz3(yv1 yv1Var, FrameLayout frameLayout, es1 es1Var, int i, long j, long j2) {
        this.a = yv1Var;
        this.K = frameLayout;
        this.L = es1Var;
        this.b = i;
        this.M = j;
        this.N = j2;
    }

    public static boolean a(pd2 pd2Var, float f, int i) {
        float r = pd2Var.getPhotoImage().r() + pd2Var.getY();
        return r > f && r < ((float) i);
    }

    public static int f() {
        float min;
        float f;
        if (nm.S1()) {
            min = nm.S0();
            f = 0.4f;
        } else {
            Point point = nm.q;
            min = Math.min(point.x, point.y);
            f = 0.5f;
        }
        return (int) ((((int) (min * f)) * 2.0f) / nm.p);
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
        TLRPC.TL_messages_stickerSet r0 = zz6.e0(this.b).r0("EmojiAnimations");
        this.c = r0;
        if (r0 == null) {
            r0 = zz6.e0(this.b).p0("EmojiAnimations");
            this.c = r0;
        }
        if (r0 == null) {
            zz6.e0(this.b).f1("EmojiAnimations", false, true);
        }
        if (this.c != null) {
            HashMap hashMap = new HashMap();
            for (int i = 0; i < this.c.documents.size(); i++) {
                hashMap.put(Long.valueOf(this.c.documents.get(i).id), this.c.documents.get(i));
            }
            for (int i2 = 0; i2 < this.c.packs.size(); i2++) {
                iuc iucVar = this.c.packs.get(i2);
                if (!Q.contains(iucVar.emoticon) && iucVar.documents.size() > 0) {
                    String str = iucVar.emoticon;
                    HashSet hashSet = P;
                    hashSet.add(str);
                    ArrayList arrayList = new ArrayList();
                    String str2 = iucVar.emoticon;
                    HashMap hashMap2 = this.e;
                    hashMap2.put(str2, arrayList);
                    for (int i3 = 0; i3 < iucVar.documents.size(); i3++) {
                        arrayList.add((TLRPC.Document) hashMap.get(iucVar.documents.get(i3)));
                    }
                    if (iucVar.emoticon.equals("❤")) {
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
            ((rz3) arrayList.get(i)).r.J();
            if (((rz3) arrayList.get(i)).j != null) {
                ((rz3) arrayList.get(i)).j.d(this.K);
            }
            i++;
        }
    }

    public final boolean d(String str, int i, TLRPC.Document document, dc7 dc7Var, int i2, boolean z, boolean z2, float f, float f2, boolean z3) {
        Random random;
        long j;
        TLRPC.Document document2;
        int abs;
        TLRPC.VideoSize K1;
        boolean z4;
        xy3 xy3Var;
        int i3 = i2;
        boolean z5 = dc7Var != null && dc7Var.j4();
        boolean z6 = (dc7Var == null || dc7Var.Q0() == null) ? false : true;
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
                            o41 o41Var = o41.x;
                            if (o41Var != null && o41Var.b == dc7Var.j1()) {
                                return false;
                            }
                            oac o1 = dc7.o1(dc7Var.k);
                            TLRPC.TL_messages_stickerSet r0 = o1.short_name != null ? zz6.e0(this.b).r0(o1.short_name) : null;
                            if (r0 == null) {
                                r0 = zz6.e0(this.b).q0(o1.id);
                            }
                            if (r0 != null) {
                                o(r0, dc7Var);
                                return false;
                            }
                            e3e e3eVar = new e3e();
                            e3eVar.stickerset = o1;
                            ConnectionsManager.getInstance(this.b).sendRequest(e3eVar, new wm(this, dc7Var, (byte) 29));
                            return false;
                        }
                        if (i5 >= 4) {
                            return false;
                        }
                        Random random2 = this.h;
                        if (z6) {
                            ksb Q0 = dc7Var.Q0();
                            wcd G0 = mk7.w1(this.b).G0();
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
                                K1 = dc7.K1(document2);
                                z5 = K1 != null;
                            }
                            K1 = null;
                        } else {
                            random = random2;
                            j = 0;
                            if (z5) {
                                document2 = dc7Var.I0();
                                K1 = dc7.K1(dc7Var.I0());
                            } else {
                                if (dc7Var == null || !dc7Var.R2()) {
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
                        rz3 rz3Var = new rz3();
                        rz3Var.h = z5;
                        rz3Var.i = z6;
                        if (!z6) {
                            rz3Var.f = ((random.nextInt() % 101) / 100.0f) * (f / 4.0f);
                            rz3Var.g = ((random.nextInt() % 101) / 100.0f) * (f2 / 4.0f);
                        }
                        rz3Var.p = i;
                        rz3Var.q = document2;
                        rz3Var.m = z3;
                        ImageReceiver imageReceiver = rz3Var.r;
                        imageReceiver.x0 = true;
                        imageReceiver.w0 = z;
                        if (apa.o() > 1) {
                            boolean z7 = z21.a;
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
                            au5 b = au5.b(document2);
                            StringBuilder sb = new StringBuilder();
                            sb.append(intValue);
                            sb.append("_");
                            imageReceiver.y1 = mob.k(sb, rz3Var.p, "_");
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(f3);
                            sb2.append("_");
                            sb2.append(f3);
                            sb2.append(z9 ? "_pcache" : "");
                            rz3Var.r.b0(b, sb2.toString(), null, "tgs", this.c, 1);
                            imageReceiver.k1 = new qz3(this, rz3Var, z, dc7Var);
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
                                imageReceiver.y1 = mob.k(sb3, rz3Var.p, "_");
                            }
                            rz3Var.q = document2;
                            au5 d = au5.d(K1, document2);
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append(f4);
                            sb4.append("_");
                            sb4.append(f4);
                            sb4.append(z10 ? "_pcache" : "");
                            rz3Var.r.b0(d, sb4.toString(), null, "tgs", this.c, 1);
                        }
                        imageReceiver.k0(ConnectionsManager.DEFAULT_DATACENTER_ID);
                        imageReceiver.L(0);
                        if (imageReceiver.x() != null) {
                            if (rz3Var.h) {
                                imageReceiver.x().J(0, false, true);
                            }
                            imageReceiver.x().start();
                        }
                        arrayList2.add(rz3Var);
                        imageReceiver.H();
                        FrameLayout frameLayout = this.K;
                        imageReceiver.n0(frameLayout);
                        frameLayout.invalidate();
                        if (z && !z8 && t9f.h(this.b).n != this.M) {
                            int i10 = this.r;
                            if (i10 != 0 && i10 != i && (xy3Var = this.H) != null) {
                                nm.r(xy3Var);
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
                            xy3 xy3Var2 = this.H;
                            if (xy3Var2 != null) {
                                nm.r(xy3Var2);
                                this.H = null;
                            }
                            xy3 xy3Var3 = new xy3((Object) this, (byte) 3);
                            this.H = xy3Var3;
                            nm.i3(xy3Var3, 500L);
                        }
                        if (!z2) {
                            return true;
                        }
                        mk7.w1(this.b).U4(11, 0, this.M, this.N, str);
                        return true;
                    }
                    if (((rz3) arrayList2.get(i4)).p == i) {
                        i5++;
                        if (!z6 && (((rz3) arrayList2.get(i4)).r.x() == null || ((rz3) arrayList2.get(i4)).r.x().u())) {
                            return false;
                        }
                    }
                    if (((rz3) arrayList2.get(i4)).q != null && document != null && ((rz3) arrayList2.get(i4)).q.id == document.id) {
                        i6++;
                    }
                    i4++;
                }
            }
        }
        return false;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Integer H1;
        if (i == ex7.A0) {
            if ("EmojiAnimations".equals((String) objArr[0])) {
                b();
                return;
            }
            return;
        }
        int i3 = ex7.c5;
        long j = this.M;
        if (i != i3) {
            if (i == 2 && (H1 = mk7.w1(this.b).H1(j, this.N)) != null && H1.intValue() == 5) {
                ay4 ay4Var = this.I;
                if (ay4Var != null) {
                    nm.r(ay4Var);
                }
                this.I = null;
                return;
            }
            return;
        }
        if (this.a != null) {
            long longValue = ((Long) objArr[0]).longValue();
            pqc pqcVar = (pqc) objArr[1];
            if (longValue == j && P.contains(pqcVar.emoticon)) {
                int i4 = pqcVar.msg_id;
                String str = pqcVar.interaction.data;
                if (str != null) {
                    try {
                        JSONArray jSONArray = j0i.c(str).getJSONArray("a");
                        for (int i5 = 0; i5 < jSONArray.length(); i5++) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i5);
                            nm.i3(new pz3(this, i4, jSONObject.optInt("i", 1) - 1), (long) (jSONObject.optDouble("t", 0.0d) * 1000.0d));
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
        dc7 dc7Var;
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
            rz3 rz3Var = (rz3) arrayList.get(i);
            if (this.a != null) {
                rz3Var.c = false;
                int i2 = 0;
                while (true) {
                    if (i2 >= this.L.getChildCount()) {
                        f = 3.0f;
                        f2 = 0.0f;
                        break;
                    }
                    View childAt = this.L.getChildAt(i2);
                    if (childAt instanceof pd2) {
                        pd2 pd2Var = (pd2) childAt;
                        dc7Var = pd2Var.getMessageObject();
                        imageReceiver = pd2Var.getPhotoImage();
                    } else if (childAt instanceof pm1) {
                        pm1 pm1Var = (pm1) childAt;
                        dc7Var = pm1Var.getMessageObject();
                        imageReceiver = pm1Var.getPhotoImage();
                    } else {
                        dc7Var = null;
                        imageReceiver = null;
                    }
                    if (dc7Var == null || dc7Var.j1() != rz3Var.p) {
                        i2++;
                    } else {
                        rz3Var.c = true;
                        float x = childAt.getX() + this.L.getX();
                        float y = childAt.getY() + this.L.getY();
                        f2 = childAt.getY();
                        float f3 = imageReceiver.Q0;
                        rz3Var.d = f3;
                        f = 3.0f;
                        rz3Var.e = imageReceiver.R0;
                        if (rz3Var.i && (childAt instanceof pd2)) {
                            pd2 pd2Var2 = (pd2) childAt;
                            float f4 = (f() * nm.p) / 1.3f;
                            float f5 = f4 / 3.0f;
                            rz3Var.d = f5;
                            rz3Var.e = f5;
                            float timeX = pd2Var2.getTimeX() + x;
                            float f6 = f4 / 2.0f;
                            rz3Var.a = Utilities.i(timeX - f6, nm.q.x - f4, 0.0f);
                            rz3Var.b = (pd2Var2.getTimeY() + y) - f6;
                        } else {
                            boolean z = rz3Var.h;
                            float f7 = x + imageReceiver.O0;
                            if (z) {
                                rz3Var.a = f7;
                                rz3Var.b = y + imageReceiver.P0;
                            } else {
                                float f8 = y + imageReceiver.P0;
                                float M = rz3Var.m ? ((-f3) * 2.0f) + nm.M(24.0f) + f7 : (-nm.M(24.0f)) + f7;
                                float f9 = f8 - imageReceiver.Q0;
                                rz3Var.a = M;
                                rz3Var.b = f9;
                            }
                        }
                    }
                }
                if (!rz3Var.c || rz3Var.e + f2 < this.a.Y9 || f2 > this.L.getMeasuredHeight() - this.a.kb) {
                    rz3Var.n = true;
                }
                if (rz3Var.h) {
                    float f10 = rz3Var.e / 2.0f;
                    boolean z2 = ((float) this.L.getMeasuredHeight()) - f2 <= f10;
                    boolean z3 = (f2 - this.a.Y9) + f10 <= 0.0f;
                    if (z2 || z3) {
                        rz3Var.n = true;
                    }
                }
                if (rz3Var.n) {
                    float f11 = rz3Var.o;
                    if (f11 != 1.0f) {
                        float i3 = Utilities.i(f11 + 0.10666667f, 1.0f, 0.0f);
                        rz3Var.o = i3;
                        rz3Var.r.setAlpha(1.0f - i3);
                        this.a.q1.invalidate();
                    }
                }
            } else {
                f = 3.0f;
                g(rz3Var);
            }
            boolean z4 = !rz3Var.l && rz3Var.n;
            if (!z4) {
                if (!rz3Var.h || rz3Var.i) {
                    en enVar = rz3Var.j;
                    if (enVar != null) {
                        float f12 = rz3Var.a + rz3Var.f;
                        float f13 = rz3Var.b + rz3Var.g;
                        float f14 = rz3Var.d * f;
                        enVar.e((int) f12, (int) f13, (int) (f12 + f14), (int) (f13 + f14));
                        rz3Var.j.b(canvas);
                    } else {
                        ImageReceiver imageReceiver2 = rz3Var.r;
                        float f15 = rz3Var.a + rz3Var.f;
                        float f16 = rz3Var.b + rz3Var.g;
                        float f17 = rz3Var.d * f;
                        imageReceiver2.g0(f15, f16, f17, f17);
                        if (rz3Var.m) {
                            rz3Var.r.g(canvas);
                        } else {
                            canvas.save();
                            canvas.scale(-1.0f, 1.0f, rz3Var.r.q(), rz3Var.r.r());
                            rz3Var.r.g(canvas);
                            canvas.restore();
                        }
                    }
                } else {
                    float f18 = rz3Var.e;
                    float f19 = 1.49926f * f18;
                    float f20 = 0.0546875f * f19;
                    float f21 = (((f18 / 2.0f) + rz3Var.b) - (f19 / 2.0f)) - (0.00279f * f19);
                    boolean z5 = rz3Var.m;
                    ImageReceiver imageReceiver3 = rz3Var.r;
                    float f22 = rz3Var.a;
                    if (z5) {
                        imageReceiver3.g0(((f22 + rz3Var.d) - f19) + f20, f21, f19, f19);
                    } else {
                        imageReceiver3.g0(f22 - f20, f21, f19, f19);
                    }
                    if (rz3Var.m) {
                        rz3Var.r.g(canvas);
                    } else {
                        canvas.save();
                        canvas.scale(-1.0f, 1.0f, rz3Var.r.q(), rz3Var.r.r());
                        rz3Var.r.g(canvas);
                        canvas.restore();
                    }
                }
            }
            en enVar2 = rz3Var.j;
            boolean c = enVar2 != null ? enVar2.c() : rz3Var.l && rz3Var.r.x() != null && rz3Var.r.x().e0 >= rz3Var.r.x().e[0] + (-2);
            if (rz3Var.o == 1.0f || c || z4) {
                rz3 rz3Var2 = (rz3) this.J.remove(i);
                if (rz3Var.h && rz3Var.r.x() != null) {
                    rz3Var2.r.x().J(0, true, true);
                }
                rz3Var2.r.J();
                en enVar3 = rz3Var2.j;
                if (enVar3 != null) {
                    enVar3.d(this.K);
                }
                i--;
            } else if (rz3Var.r.x() != null && rz3Var.r.x().m0) {
                rz3Var.l = true;
            } else if (rz3Var.r.x() != null && !rz3Var.r.x().m0) {
                rz3Var.r.x().J(0, true, false);
                rz3Var.r.x().start();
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
        ex7.f(this.b).b(this, ex7.A0);
        ex7.f(this.b).b(this, ex7.c5);
        ex7.f(this.b).b(this, 2);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.J;
            if (i >= arrayList.size()) {
                return;
            }
            ((rz3) arrayList.get(i)).r.H();
            if (((rz3) arrayList.get(i)).j != null) {
                ((rz3) arrayList.get(i)).j.f(this.K);
            }
            i++;
        }
    }

    public final void j() {
        int i = 0;
        this.n = false;
        ex7.f(this.b).n(this, ex7.A0);
        ex7.f(this.b).n(this, ex7.c5);
        ex7.f(this.b).n(this, 2);
        while (true) {
            ArrayList arrayList = this.J;
            if (i >= arrayList.size()) {
                arrayList.clear();
                return;
            }
            ((rz3) arrayList.get(i)).r.J();
            if (((rz3) arrayList.get(i)).j != null) {
                ((rz3) arrayList.get(i)).j.d(this.K);
            }
            i++;
        }
    }

    public final void k(pd2 pd2Var, yv1 yv1Var, boolean z) {
        if (yv1Var.C() || pd2Var.getMessageObject() == null || pd2Var.getMessageObject().j1() < 0) {
            return;
        }
        if (pd2Var.getMessageObject().j4() || yv1Var.f != null) {
            boolean z2 = false;
            boolean n = n(pd2Var, -1, z, false);
            if (z && n) {
                String d2 = pd2Var.getMessageObject().d2();
                if (!g14.a(d2) && !"🍑".equals(d2) && !"⚰".equals(d2) && !pd2Var.getMessageObject().j4() && !pd2Var.getMessageObject().R2()) {
                    try {
                        pd2Var.performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                }
            }
            if (pd2Var.getMessageObject().j4() || pd2Var.getEffect() != null || (!z && pd2Var.getMessageObject().o != null)) {
                pd2Var.getMessageObject().R = false;
                pd2Var.getMessageObject().k.premiumEffectWasPlayed = true;
                yv1Var.getMessagesStorage().e2(this.M, pd2Var.getMessageObject().k);
                return;
            }
            Integer H1 = mk7.w1(this.b).H1(this.M, this.N);
            if ((H1 == null || H1.intValue() != 5) && this.I == null && n) {
                o41 o41Var = o41.x;
                if ((o41Var == null || !o41Var.m) && apa.Z0 > 0 && t9f.h(this.b).e() != yv1Var.f.id) {
                    apa.Z0--;
                    a.b.getSharedPreferences("mainconfig", 0).edit().putInt("emojiInteractionsHintCount", apa.Z0).apply();
                    gdb gdbVar = new gdb(yv1Var.getParentActivity(), null, 1, -1, pd2Var.getMessageObject().R2() ? pd2Var.getMessageObject().I0() : zz6.e0(this.b).W(pd2Var.getMessageObject().d2()), yv1Var.getResourceProvider());
                    gdbVar.c.setVisibility(8);
                    gdbVar.b.setText(oz3.m(nm.X2(fj6.a0("EmojiInteractionTapHint", null, 2131751100, yv1Var.f.first_name)), gdbVar.b.getPaint().getFontMetricsInt(), false, null, 0));
                    gdbVar.b.setTypeface(null);
                    gdbVar.b.setMaxLines(3);
                    gdbVar.b.setSingleLine(false);
                    ay4 ay4Var = new ay4((Object) this, (Object) o41.g(yv1Var, gdbVar, 2750), z2, (byte) 7);
                    this.I = ay4Var;
                    nm.i3(ay4Var, 1500L);
                }
            }
        }
    }

    public final void l(pd2 pd2Var) {
        ArrayList arrayList;
        dc7 messageObject = pd2Var.getMessageObject();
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
                zz6.e0(this.b).o1(au5.b(document), 2);
            }
        }
    }

    public final boolean n(pd2 pd2Var, int i, boolean z, boolean z2) {
        if (pd2Var == null || this.J.size() > 12) {
            return false;
        }
        dc7 messageObject = pd2Var.getMessageObject();
        if (pd2Var.getEffect() == null && !pd2Var.getPhotoImage().D()) {
            return false;
        }
        String d2 = messageObject.d2();
        if (d2 == null) {
            d2 = messageObject.k.message;
        }
        if (pd2Var.getEffect() == null && d2 == null) {
            return false;
        }
        float f = pd2Var.getPhotoImage().R0;
        float f2 = pd2Var.getPhotoImage().Q0;
        if (pd2Var.getEffect() != null || (f > 0.0f && f2 > 0.0f)) {
            return d(p(d2), pd2Var.getMessageObject().j1(), pd2Var.getMessageObject().I0(), messageObject, i, z, z2, f2, f, pd2Var.getMessageObject().c4());
        }
        return false;
    }

    public final void o(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, dc7 dc7Var) {
        yv1 yv1Var = this.a;
        if (yv1Var == null || mk7.w1(this.b).R3() || yv1Var.getParentActivity() == null) {
            return;
        }
        gdb gdbVar = new gdb(this.K.getContext(), null, 1, -1, dc7Var.I0(), yv1Var.getResourceProvider());
        gdbVar.b.setText(tL_messages_stickerSet.set.title);
        gdbVar.c.setText(fj6.M0(2131746481, null));
        m41 m41Var = new m41(yv1Var.getResourceProvider(), yv1Var.getParentActivity(), true);
        gdbVar.setButton(m41Var);
        m41Var.b = new ah3(this, dc7Var, (byte) 29);
        m41Var.e(fj6.M0(2131742974, null));
        o41 g = o41.g(yv1Var, gdbVar, 2750);
        g.b = dc7Var.j1();
        g.j();
    }

    public void h() {
    }

    public void g(rz3 rz3Var) {
    }

    public sz3(int i, FrameLayout frameLayout) {
        this.K = frameLayout;
        this.b = i;
    }
}
