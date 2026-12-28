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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class rz3 implements uv7 {
    public static final HashSet P = new HashSet();
    public static final HashSet Q;
    public wy3 H;
    public zx4 I;
    public final FrameLayout K;
    public final cs1 L;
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

    public rz3(yv1 yv1Var, FrameLayout frameLayout, cs1 cs1Var, int i, long j, long j2) {
        this.a = yv1Var;
        this.K = frameLayout;
        this.L = cs1Var;
        this.b = i;
        this.M = j;
        this.N = j2;
    }

    public static boolean a(od2 od2Var, float f, int i) {
        float r = od2Var.getPhotoImage().r() + od2Var.getY();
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
        TLRPC.TL_messages_stickerSet r0 = sy6.e0(this.b).r0("EmojiAnimations");
        this.c = r0;
        if (r0 == null) {
            r0 = sy6.e0(this.b).p0("EmojiAnimations");
            this.c = r0;
        }
        if (r0 == null) {
            sy6.e0(this.b).f1("EmojiAnimations", false, true);
        }
        if (this.c != null) {
            HashMap hashMap = new HashMap();
            for (int i = 0; i < this.c.documents.size(); i++) {
                hashMap.put(Long.valueOf(this.c.documents.get(i).id), this.c.documents.get(i));
            }
            for (int i2 = 0; i2 < this.c.packs.size(); i2++) {
                qrc qrcVar = this.c.packs.get(i2);
                if (!Q.contains(qrcVar.emoticon) && qrcVar.documents.size() > 0) {
                    String str = qrcVar.emoticon;
                    HashSet hashSet = P;
                    hashSet.add(str);
                    ArrayList arrayList = new ArrayList();
                    String str2 = qrcVar.emoticon;
                    HashMap hashMap2 = this.e;
                    hashMap2.put(str2, arrayList);
                    for (int i3 = 0; i3 < qrcVar.documents.size(); i3++) {
                        arrayList.add((TLRPC.Document) hashMap.get(qrcVar.documents.get(i3)));
                    }
                    if (qrcVar.emoticon.equals("❤")) {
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
            ((qz3) arrayList.get(i)).r.J();
            if (((qz3) arrayList.get(i)).j != null) {
                ((qz3) arrayList.get(i)).j.d(this.K);
            }
            i++;
        }
    }

    public final boolean d(String str, int i, TLRPC.Document document, xa7 xa7Var, int i2, boolean z, boolean z2, float f, float f2, boolean z3) {
        Random random;
        long j;
        TLRPC.Document document2;
        int abs;
        TLRPC.VideoSize K1;
        boolean z4;
        wy3 wy3Var;
        int i3 = i2;
        boolean z5 = xa7Var != null && xa7Var.i4();
        boolean z6 = (xa7Var == null || xa7Var.Q0() == null) ? false : true;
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
                            n41 n41Var = n41.x;
                            if (n41Var != null && n41Var.b == xa7Var.j1()) {
                                return false;
                            }
                            x7c o1 = xa7.o1(xa7Var.k);
                            TLRPC.TL_messages_stickerSet r0 = o1.short_name != null ? sy6.e0(this.b).r0(o1.short_name) : null;
                            if (r0 == null) {
                                r0 = sy6.e0(this.b).q0(o1.id);
                            }
                            if (r0 != null) {
                                o(r0, xa7Var);
                                return false;
                            }
                            h0e h0eVar = new h0e();
                            h0eVar.stickerset = o1;
                            ConnectionsManager.getInstance(this.b).sendRequest(h0eVar, new wm(this, xa7Var, (byte) 29));
                            return false;
                        }
                        if (i5 >= 4) {
                            return false;
                        }
                        Random random2 = this.h;
                        if (z6) {
                            cqb Q0 = xa7Var.Q0();
                            cad G0 = gj7.w1(this.b).G0();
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
                                K1 = xa7.K1(document2);
                                z5 = K1 != null;
                            }
                            K1 = null;
                        } else {
                            random = random2;
                            j = 0;
                            if (z5) {
                                document2 = xa7Var.I0();
                                K1 = xa7.K1(xa7Var.I0());
                            } else {
                                if (xa7Var == null || !xa7Var.Q2()) {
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
                        qz3 qz3Var = new qz3();
                        qz3Var.h = z5;
                        qz3Var.i = z6;
                        if (!z6) {
                            qz3Var.f = ((random.nextInt() % 101) / 100.0f) * (f / 4.0f);
                            qz3Var.g = ((random.nextInt() % 101) / 100.0f) * (f2 / 4.0f);
                        }
                        qz3Var.p = i;
                        qz3Var.q = document2;
                        qz3Var.m = z3;
                        ImageReceiver imageReceiver = qz3Var.r;
                        imageReceiver.x0 = true;
                        imageReceiver.w0 = z;
                        if (fna.o() > 1) {
                            boolean z7 = y21.a;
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
                            yt5 b = yt5.b(document2);
                            StringBuilder sb = new StringBuilder();
                            sb.append(intValue);
                            sb.append("_");
                            imageReceiver.y1 = emb.k(sb, qz3Var.p, "_");
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(f3);
                            sb2.append("_");
                            sb2.append(f3);
                            sb2.append(z9 ? "_pcache" : "");
                            qz3Var.r.b0(b, sb2.toString(), null, "tgs", this.c, 1);
                            imageReceiver.k1 = new pz3(this, qz3Var, z, xa7Var);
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
                                imageReceiver.y1 = emb.k(sb3, qz3Var.p, "_");
                            }
                            qz3Var.q = document2;
                            yt5 d = yt5.d(K1, document2);
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append(f4);
                            sb4.append("_");
                            sb4.append(f4);
                            sb4.append(z10 ? "_pcache" : "");
                            qz3Var.r.b0(d, sb4.toString(), null, "tgs", this.c, 1);
                        }
                        imageReceiver.k0(ConnectionsManager.DEFAULT_DATACENTER_ID);
                        imageReceiver.L(0);
                        if (imageReceiver.x() != null) {
                            if (qz3Var.h) {
                                imageReceiver.x().J(0, false, true);
                            }
                            imageReceiver.x().start();
                        }
                        arrayList2.add(qz3Var);
                        imageReceiver.H();
                        FrameLayout frameLayout = this.K;
                        imageReceiver.n0(frameLayout);
                        frameLayout.invalidate();
                        if (z && !z8 && b6f.h(this.b).n != this.M) {
                            int i10 = this.r;
                            if (i10 != 0 && i10 != i && (wy3Var = this.H) != null) {
                                nm.r(wy3Var);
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
                            wy3 wy3Var2 = this.H;
                            if (wy3Var2 != null) {
                                nm.r(wy3Var2);
                                this.H = null;
                            }
                            wy3 wy3Var3 = new wy3((Object) this, (byte) 3);
                            this.H = wy3Var3;
                            nm.i3(wy3Var3, 500L);
                        }
                        if (!z2) {
                            return true;
                        }
                        gj7.w1(this.b).W4(11, 0, this.M, this.N, str);
                        return true;
                    }
                    if (((qz3) arrayList2.get(i4)).p == i) {
                        i5++;
                        if (!z6 && (((qz3) arrayList2.get(i4)).r.x() == null || ((qz3) arrayList2.get(i4)).r.x().u())) {
                            return false;
                        }
                    }
                    if (((qz3) arrayList2.get(i4)).q != null && document != null && ((qz3) arrayList2.get(i4)).q.id == document.id) {
                        i6++;
                    }
                    i4++;
                }
            }
        }
        return false;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Integer H1;
        if (i == yv7.A0) {
            if ("EmojiAnimations".equals((String) objArr[0])) {
                b();
                return;
            }
            return;
        }
        int i3 = yv7.c5;
        long j = this.M;
        if (i != i3) {
            if (i == 2 && (H1 = gj7.w1(this.b).H1(j, this.N)) != null && H1.intValue() == 5) {
                zx4 zx4Var = this.I;
                if (zx4Var != null) {
                    nm.r(zx4Var);
                }
                this.I = null;
                return;
            }
            return;
        }
        if (this.a != null) {
            long longValue = ((Long) objArr[0]).longValue();
            xnc xncVar = (xnc) objArr[1];
            if (longValue == j && P.contains(xncVar.emoticon)) {
                int i4 = xncVar.msg_id;
                String str = xncVar.interaction.data;
                if (str != null) {
                    try {
                        JSONArray jSONArray = twh.c(str).getJSONArray("a");
                        for (int i5 = 0; i5 < jSONArray.length(); i5++) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i5);
                            nm.i3(new oz3(this, i4, jSONObject.optInt("i", 1) - 1), (long) (jSONObject.optDouble("t", 0.0d) * 1000.0d));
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
        xa7 xa7Var;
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
            qz3 qz3Var = (qz3) arrayList.get(i);
            if (this.a != null) {
                qz3Var.c = false;
                int i2 = 0;
                while (true) {
                    if (i2 >= this.L.getChildCount()) {
                        f = 3.0f;
                        f2 = 0.0f;
                        break;
                    }
                    View childAt = this.L.getChildAt(i2);
                    if (childAt instanceof od2) {
                        od2 od2Var = (od2) childAt;
                        xa7Var = od2Var.getMessageObject();
                        imageReceiver = od2Var.getPhotoImage();
                    } else if (childAt instanceof om1) {
                        om1 om1Var = (om1) childAt;
                        xa7Var = om1Var.getMessageObject();
                        imageReceiver = om1Var.getPhotoImage();
                    } else {
                        xa7Var = null;
                        imageReceiver = null;
                    }
                    if (xa7Var == null || xa7Var.j1() != qz3Var.p) {
                        i2++;
                    } else {
                        qz3Var.c = true;
                        float x = childAt.getX() + this.L.getX();
                        float y = childAt.getY() + this.L.getY();
                        f2 = childAt.getY();
                        float f3 = imageReceiver.Q0;
                        qz3Var.d = f3;
                        f = 3.0f;
                        qz3Var.e = imageReceiver.R0;
                        if (qz3Var.i && (childAt instanceof od2)) {
                            od2 od2Var2 = (od2) childAt;
                            float f4 = (f() * nm.p) / 1.3f;
                            float f5 = f4 / 3.0f;
                            qz3Var.d = f5;
                            qz3Var.e = f5;
                            float timeX = od2Var2.getTimeX() + x;
                            float f6 = f4 / 2.0f;
                            qz3Var.a = Utilities.i(timeX - f6, nm.q.x - f4, 0.0f);
                            qz3Var.b = (od2Var2.getTimeY() + y) - f6;
                        } else {
                            boolean z = qz3Var.h;
                            float f7 = x + imageReceiver.O0;
                            if (z) {
                                qz3Var.a = f7;
                                qz3Var.b = y + imageReceiver.P0;
                            } else {
                                float f8 = y + imageReceiver.P0;
                                float M = qz3Var.m ? ((-f3) * 2.0f) + nm.M(24.0f) + f7 : (-nm.M(24.0f)) + f7;
                                float f9 = f8 - imageReceiver.Q0;
                                qz3Var.a = M;
                                qz3Var.b = f9;
                            }
                        }
                    }
                }
                if (!qz3Var.c || qz3Var.e + f2 < this.a.Y9 || f2 > this.L.getMeasuredHeight() - this.a.kb) {
                    qz3Var.n = true;
                }
                if (qz3Var.h) {
                    float f10 = qz3Var.e / 2.0f;
                    boolean z2 = ((float) this.L.getMeasuredHeight()) - f2 <= f10;
                    boolean z3 = (f2 - this.a.Y9) + f10 <= 0.0f;
                    if (z2 || z3) {
                        qz3Var.n = true;
                    }
                }
                if (qz3Var.n) {
                    float f11 = qz3Var.o;
                    if (f11 != 1.0f) {
                        float i3 = Utilities.i(f11 + 0.10666667f, 1.0f, 0.0f);
                        qz3Var.o = i3;
                        qz3Var.r.setAlpha(1.0f - i3);
                        this.a.q1.invalidate();
                    }
                }
            } else {
                f = 3.0f;
                g(qz3Var);
            }
            boolean z4 = !qz3Var.l && qz3Var.n;
            if (!z4) {
                if (!qz3Var.h || qz3Var.i) {
                    en enVar = qz3Var.j;
                    if (enVar != null) {
                        float f12 = qz3Var.a + qz3Var.f;
                        float f13 = qz3Var.b + qz3Var.g;
                        float f14 = qz3Var.d * f;
                        enVar.e((int) f12, (int) f13, (int) (f12 + f14), (int) (f13 + f14));
                        qz3Var.j.b(canvas);
                    } else {
                        ImageReceiver imageReceiver2 = qz3Var.r;
                        float f15 = qz3Var.a + qz3Var.f;
                        float f16 = qz3Var.b + qz3Var.g;
                        float f17 = qz3Var.d * f;
                        imageReceiver2.g0(f15, f16, f17, f17);
                        if (qz3Var.m) {
                            qz3Var.r.g(canvas);
                        } else {
                            canvas.save();
                            canvas.scale(-1.0f, 1.0f, qz3Var.r.q(), qz3Var.r.r());
                            qz3Var.r.g(canvas);
                            canvas.restore();
                        }
                    }
                } else {
                    float f18 = qz3Var.e;
                    float f19 = 1.49926f * f18;
                    float f20 = 0.0546875f * f19;
                    float f21 = (((f18 / 2.0f) + qz3Var.b) - (f19 / 2.0f)) - (0.00279f * f19);
                    boolean z5 = qz3Var.m;
                    ImageReceiver imageReceiver3 = qz3Var.r;
                    float f22 = qz3Var.a;
                    if (z5) {
                        imageReceiver3.g0(((f22 + qz3Var.d) - f19) + f20, f21, f19, f19);
                    } else {
                        imageReceiver3.g0(f22 - f20, f21, f19, f19);
                    }
                    if (qz3Var.m) {
                        qz3Var.r.g(canvas);
                    } else {
                        canvas.save();
                        canvas.scale(-1.0f, 1.0f, qz3Var.r.q(), qz3Var.r.r());
                        qz3Var.r.g(canvas);
                        canvas.restore();
                    }
                }
            }
            en enVar2 = qz3Var.j;
            boolean c = enVar2 != null ? enVar2.c() : qz3Var.l && qz3Var.r.x() != null && qz3Var.r.x().e0 >= qz3Var.r.x().e[0] + (-2);
            if (qz3Var.o == 1.0f || c || z4) {
                qz3 qz3Var2 = (qz3) this.J.remove(i);
                if (qz3Var.h && qz3Var.r.x() != null) {
                    qz3Var2.r.x().J(0, true, true);
                }
                qz3Var2.r.J();
                en enVar3 = qz3Var2.j;
                if (enVar3 != null) {
                    enVar3.d(this.K);
                }
                i--;
            } else if (qz3Var.r.x() != null && qz3Var.r.x().m0) {
                qz3Var.l = true;
            } else if (qz3Var.r.x() != null && !qz3Var.r.x().m0) {
                qz3Var.r.x().J(0, true, false);
                qz3Var.r.x().start();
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
        yv7.f(this.b).b(this, yv7.A0);
        yv7.f(this.b).b(this, yv7.c5);
        yv7.f(this.b).b(this, 2);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.J;
            if (i >= arrayList.size()) {
                return;
            }
            ((qz3) arrayList.get(i)).r.H();
            if (((qz3) arrayList.get(i)).j != null) {
                ((qz3) arrayList.get(i)).j.f(this.K);
            }
            i++;
        }
    }

    public final void j() {
        int i = 0;
        this.n = false;
        yv7.f(this.b).n(this, yv7.A0);
        yv7.f(this.b).n(this, yv7.c5);
        yv7.f(this.b).n(this, 2);
        while (true) {
            ArrayList arrayList = this.J;
            if (i >= arrayList.size()) {
                arrayList.clear();
                return;
            }
            ((qz3) arrayList.get(i)).r.J();
            if (((qz3) arrayList.get(i)).j != null) {
                ((qz3) arrayList.get(i)).j.d(this.K);
            }
            i++;
        }
    }

    public final void k(od2 od2Var, yv1 yv1Var, boolean z) {
        if (yv1Var.C() || od2Var.getMessageObject() == null || od2Var.getMessageObject().j1() < 0) {
            return;
        }
        if (od2Var.getMessageObject().i4() || yv1Var.f != null) {
            boolean z2 = false;
            boolean n = n(od2Var, -1, z, false);
            if (z && n) {
                String d2 = od2Var.getMessageObject().d2();
                if (!f14.a(d2) && !"🍑".equals(d2) && !"⚰".equals(d2) && !od2Var.getMessageObject().i4() && !od2Var.getMessageObject().Q2()) {
                    try {
                        od2Var.performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                }
            }
            if (od2Var.getMessageObject().i4() || od2Var.getEffect() != null || (!z && od2Var.getMessageObject().o != null)) {
                od2Var.getMessageObject().R = false;
                od2Var.getMessageObject().k.premiumEffectWasPlayed = true;
                yv1Var.getMessagesStorage().d2(this.M, od2Var.getMessageObject().k);
                return;
            }
            Integer H1 = gj7.w1(this.b).H1(this.M, this.N);
            if ((H1 == null || H1.intValue() != 5) && this.I == null && n) {
                n41 n41Var = n41.x;
                if ((n41Var == null || !n41Var.m) && fna.Z0 > 0 && b6f.h(this.b).e() != yv1Var.f.id) {
                    fna.Z0--;
                    a.b.getSharedPreferences("mainconfig", 0).edit().putInt("emojiInteractionsHintCount", fna.Z0).apply();
                    nbb nbbVar = new nbb(yv1Var.getParentActivity(), null, 1, -1, od2Var.getMessageObject().Q2() ? od2Var.getMessageObject().I0() : sy6.e0(this.b).W(od2Var.getMessageObject().d2()), yv1Var.getResourceProvider());
                    nbbVar.c.setVisibility(8);
                    nbbVar.b.setText(nz3.m(nm.X2(ki6.a0("EmojiInteractionTapHint", null, 2131751100, yv1Var.f.first_name)), nbbVar.b.getPaint().getFontMetricsInt(), false, null, 0));
                    nbbVar.b.setTypeface(null);
                    nbbVar.b.setMaxLines(3);
                    nbbVar.b.setSingleLine(false);
                    zx4 zx4Var = new zx4((Object) this, (Object) n41.g(yv1Var, nbbVar, 2750), z2, (byte) 7);
                    this.I = zx4Var;
                    nm.i3(zx4Var, 1500L);
                }
            }
        }
    }

    public final void l(od2 od2Var) {
        ArrayList arrayList;
        xa7 messageObject = od2Var.getMessageObject();
        if (messageObject.i4()) {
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
                sy6.e0(this.b).o1(yt5.b(document), 2);
            }
        }
    }

    public final boolean n(od2 od2Var, int i, boolean z, boolean z2) {
        if (od2Var == null || this.J.size() > 12) {
            return false;
        }
        xa7 messageObject = od2Var.getMessageObject();
        if (od2Var.getEffect() == null && !od2Var.getPhotoImage().D()) {
            return false;
        }
        String d2 = messageObject.d2();
        if (d2 == null) {
            d2 = messageObject.k.message;
        }
        if (od2Var.getEffect() == null && d2 == null) {
            return false;
        }
        float f = od2Var.getPhotoImage().R0;
        float f2 = od2Var.getPhotoImage().Q0;
        if (od2Var.getEffect() != null || (f > 0.0f && f2 > 0.0f)) {
            return d(p(d2), od2Var.getMessageObject().j1(), od2Var.getMessageObject().I0(), messageObject, i, z, z2, f2, f, od2Var.getMessageObject().b4());
        }
        return false;
    }

    public final void o(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, xa7 xa7Var) {
        yv1 yv1Var = this.a;
        if (yv1Var == null || gj7.w1(this.b).T3() || yv1Var.getParentActivity() == null) {
            return;
        }
        nbb nbbVar = new nbb(this.K.getContext(), null, 1, -1, xa7Var.I0(), yv1Var.getResourceProvider());
        nbbVar.b.setText(tL_messages_stickerSet.set.title);
        nbbVar.c.setText(ki6.M0(2131746514, null));
        l41 l41Var = new l41(yv1Var.getResourceProvider(), yv1Var.getParentActivity(), true);
        nbbVar.setButton(l41Var);
        l41Var.b = new zg3(this, xa7Var, (byte) 29);
        l41Var.e(ki6.M0(2131743009, null));
        n41 g = n41.g(yv1Var, nbbVar, 2750);
        g.b = xa7Var.j1();
        g.j();
    }

    public void h() {
    }

    public void g(qz3 qz3Var) {
    }

    public rz3(int i, FrameLayout frameLayout) {
        this.K = frameLayout;
        this.b = i;
    }
}
