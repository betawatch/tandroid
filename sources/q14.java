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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class q14 implements r18 {
    public static final HashSet P = new HashSet();
    public static final HashSet Q;
    public pi3 H;
    public a15 I;
    public final FrameLayout K;
    public final xs1 L;
    public final long M;
    public final long N;
    public HashMap O;
    public final zw1 a;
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

    public q14(zw1 zw1Var, FrameLayout frameLayout, xs1 xs1Var, int i, long j, long j2) {
        this.a = zw1Var;
        this.K = frameLayout;
        this.L = xs1Var;
        this.b = i;
        this.M = j;
        this.N = j2;
    }

    public static boolean a(bf2 bf2Var, float f, int i) {
        float r = bf2Var.getPhotoImage().r() + bf2Var.getY();
        return r > f && r < ((float) i);
    }

    public static int f() {
        float min;
        float f;
        if (cm.R1()) {
            min = cm.R0();
            f = 0.4f;
        } else {
            Point point = cm.q;
            min = Math.min(point.x, point.y);
            f = 0.5f;
        }
        return (int) ((((int) (min * f)) * 2.0f) / cm.p);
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
        TLRPC.TL_messages_stickerSet q0 = l47.d0(this.b).q0("EmojiAnimations");
        this.c = q0;
        if (q0 == null) {
            q0 = l47.d0(this.b).o0("EmojiAnimations");
            this.c = q0;
        }
        if (q0 == null) {
            l47.d0(this.b).e1("EmojiAnimations", false, true);
        }
        if (this.c != null) {
            HashMap hashMap = new HashMap();
            for (int i = 0; i < this.c.documents.size(); i++) {
                hashMap.put(Long.valueOf(this.c.documents.get(i).id), this.c.documents.get(i));
            }
            for (int i2 = 0; i2 < this.c.packs.size(); i2++) {
                TLRPC.TL_stickerPack tL_stickerPack = this.c.packs.get(i2);
                if (!Q.contains(tL_stickerPack.emoticon) && tL_stickerPack.documents.size() > 0) {
                    String str = tL_stickerPack.emoticon;
                    HashSet hashSet = P;
                    hashSet.add(str);
                    ArrayList arrayList = new ArrayList();
                    String str2 = tL_stickerPack.emoticon;
                    HashMap hashMap2 = this.e;
                    hashMap2.put(str2, arrayList);
                    for (int i3 = 0; i3 < tL_stickerPack.documents.size(); i3++) {
                        arrayList.add((TLRPC.Document) hashMap.get(tL_stickerPack.documents.get(i3)));
                    }
                    if (tL_stickerPack.emoticon.equals("❤")) {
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
            ((p14) arrayList.get(i)).r.J();
            if (((p14) arrayList.get(i)).j != null) {
                ((p14) arrayList.get(i)).j.d(this.K);
            }
            i++;
        }
    }

    public final boolean d(String str, int i, TLRPC.Document document, ug7 ug7Var, int i2, boolean z, boolean z2, float f, float f2, boolean z3) {
        Random random;
        long j;
        TLRPC.Document document2;
        int abs;
        TLRPC.VideoSize G1;
        boolean z4;
        pi3 pi3Var;
        int i3 = i2;
        boolean z5 = ug7Var != null && ug7Var.a4();
        boolean z6 = (ug7Var == null || ug7Var.N0() == null) ? false : true;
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
                            w41 w41Var = w41.x;
                            if (w41Var != null && w41Var.b == ug7Var.f1()) {
                                return false;
                            }
                            TLRPC.InputStickerSet k1 = ug7.k1(ug7Var.k);
                            TLRPC.TL_messages_stickerSet q0 = k1.short_name != null ? l47.d0(this.b).q0(k1.short_name) : null;
                            if (q0 == null) {
                                q0 = l47.d0(this.b).p0(k1.id);
                            }
                            if (q0 != null) {
                                o(q0, ug7Var);
                                return false;
                            }
                            TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
                            tL_messages_getStickerSet.stickerset = k1;
                            ConnectionsManager.getInstance(this.b).sendRequest(tL_messages_getStickerSet, new lm(this, ug7Var, (byte) 29));
                            return false;
                        }
                        if (i5 >= 4) {
                            return false;
                        }
                        Random random2 = this.h;
                        if (z6) {
                            TLRPC.TL_availableEffect N0 = ug7Var.N0();
                            TLRPC.messages_AvailableEffects E0 = ep7.s1(this.b).E0();
                            if (E0 == null) {
                                return false;
                            }
                            j = 0;
                            long j2 = N0.effect_animation_id;
                            if (j2 == 0) {
                                j2 = N0.effect_sticker_id;
                            }
                            random = random2;
                            int i7 = 0;
                            while (true) {
                                if (i7 >= E0.documents.size()) {
                                    document2 = null;
                                    break;
                                }
                                document2 = E0.documents.get(i7);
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
                            if (N0.effect_sticker_id != 0) {
                                G1 = ug7.G1(document2);
                                z5 = G1 != null;
                            }
                            G1 = null;
                        } else {
                            random = random2;
                            j = 0;
                            if (z5) {
                                document2 = ug7Var.F0();
                                G1 = ug7.G1(ug7Var.F0());
                            } else {
                                if (ug7Var == null || !ug7Var.K2()) {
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
                                G1 = null;
                            }
                        }
                        if (document2 == null && G1 == null) {
                            return false;
                        }
                        p14 p14Var = new p14();
                        p14Var.h = z5;
                        p14Var.i = z6;
                        if (!z6) {
                            p14Var.f = ((random.nextInt() % 101) / 100.0f) * (f / 4.0f);
                            p14Var.g = ((random.nextInt() % 101) / 100.0f) * (f2 / 4.0f);
                        }
                        p14Var.p = i;
                        p14Var.q = document2;
                        p14Var.m = z3;
                        ImageReceiver imageReceiver = p14Var.r;
                        imageReceiver.x0 = true;
                        imageReceiver.w0 = z;
                        if (hwa.o() > 1) {
                            boolean z7 = g31.a;
                            z4 = false;
                        } else {
                            z4 = true;
                        }
                        int i9 = i3;
                        HashMap hashMap2 = this.f;
                        boolean z8 = z5;
                        if (G1 == null) {
                            int f3 = f();
                            boolean z9 = z4;
                            Integer num = (Integer) hashMap2.get(Long.valueOf(document2.id));
                            int intValue = (num == null ? 0 : num.intValue()) + 1;
                            hashMap2.put(Long.valueOf(document2.id), Integer.valueOf(intValue));
                            qy5 b = qy5.b(document2);
                            StringBuilder sb = new StringBuilder();
                            sb.append(intValue);
                            sb.append("_");
                            imageReceiver.y1 = cyb.h(sb, p14Var.p, "_");
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(f3);
                            sb2.append("_");
                            sb2.append(f3);
                            sb2.append(z9 ? "_pcache" : "");
                            p14Var.r.c0(b, sb2.toString(), null, "tgs", this.c, 1);
                            imageReceiver.k1 = new o14(this, p14Var, z, ug7Var);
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
                                imageReceiver.y1 = cyb.h(sb3, p14Var.p, "_");
                            }
                            p14Var.q = document2;
                            qy5 d = qy5.d(G1, document2);
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append(f4);
                            sb4.append("_");
                            sb4.append(f4);
                            sb4.append(z10 ? "_pcache" : "");
                            p14Var.r.c0(d, sb4.toString(), null, "tgs", this.c, 1);
                        }
                        imageReceiver.l0(ConnectionsManager.DEFAULT_DATACENTER_ID);
                        imageReceiver.L(0);
                        if (imageReceiver.x() != null) {
                            if (p14Var.h) {
                                imageReceiver.x().J(0, false, true);
                            }
                            imageReceiver.x().start();
                        }
                        arrayList2.add(p14Var);
                        imageReceiver.H();
                        FrameLayout frameLayout = this.K;
                        imageReceiver.o0(frameLayout);
                        frameLayout.invalidate();
                        if (z && !z8 && ztc.h(this.b).n != this.M) {
                            int i10 = this.r;
                            if (i10 != 0 && i10 != i && (pi3Var = this.H) != null) {
                                cm.r(pi3Var);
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
                            pi3 pi3Var2 = this.H;
                            if (pi3Var2 != null) {
                                cm.r(pi3Var2);
                                this.H = null;
                            }
                            pi3 pi3Var3 = new pi3((Object) this, (byte) 28);
                            this.H = pi3Var3;
                            cm.g3(pi3Var3, 500L);
                        }
                        if (!z2) {
                            return true;
                        }
                        ep7.s1(this.b).Q4(11, 0, this.M, this.N, str);
                        return true;
                    }
                    if (((p14) arrayList2.get(i4)).p == i) {
                        i5++;
                        if (!z6 && (((p14) arrayList2.get(i4)).r.x() == null || ((p14) arrayList2.get(i4)).r.x().u())) {
                            return false;
                        }
                    }
                    if (((p14) arrayList2.get(i4)).q != null && document != null && ((p14) arrayList2.get(i4)).q.id == document.id) {
                        i6++;
                    }
                    i4++;
                }
            }
        }
        return false;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Integer D1;
        if (i == v18.A0) {
            if ("EmojiAnimations".equals((String) objArr[0])) {
                b();
                return;
            }
            return;
        }
        int i3 = v18.Y4;
        long j = this.M;
        if (i != i3) {
            if (i == 2 && (D1 = ep7.s1(this.b).D1(j, this.N)) != null && D1.intValue() == 5) {
                a15 a15Var = this.I;
                if (a15Var != null) {
                    cm.r(a15Var);
                }
                this.I = null;
                return;
            }
            return;
        }
        if (this.a != null) {
            long longValue = ((Long) objArr[0]).longValue();
            TLRPC.TL_sendMessageEmojiInteraction tL_sendMessageEmojiInteraction = (TLRPC.TL_sendMessageEmojiInteraction) objArr[1];
            if (longValue == j && P.contains(tL_sendMessageEmojiInteraction.emoticon)) {
                int i4 = tL_sendMessageEmojiInteraction.msg_id;
                if (tL_sendMessageEmojiInteraction.interaction.data != null) {
                    try {
                        JSONArray jSONArray = new JSONObject(tL_sendMessageEmojiInteraction.interaction.data).getJSONArray("a");
                        for (int i5 = 0; i5 < jSONArray.length(); i5++) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i5);
                            cm.g3(new n14(this, i4, jSONObject.optInt("i", 1) - 1), (long) (jSONObject.optDouble("t", 0.0d) * 1000.0d));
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
        ug7 ug7Var;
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
            p14 p14Var = (p14) arrayList.get(i);
            if (this.a != null) {
                p14Var.c = false;
                int i2 = 0;
                while (true) {
                    if (i2 >= this.L.getChildCount()) {
                        f = 3.0f;
                        f2 = 0.0f;
                        break;
                    }
                    View childAt = this.L.getChildAt(i2);
                    if (childAt instanceof bf2) {
                        bf2 bf2Var = (bf2) childAt;
                        ug7Var = bf2Var.getMessageObject();
                        imageReceiver = bf2Var.getPhotoImage();
                    } else if (childAt instanceof hn1) {
                        hn1 hn1Var = (hn1) childAt;
                        ug7Var = hn1Var.getMessageObject();
                        imageReceiver = hn1Var.getPhotoImage();
                    } else {
                        ug7Var = null;
                        imageReceiver = null;
                    }
                    if (ug7Var == null || ug7Var.f1() != p14Var.p) {
                        i2++;
                    } else {
                        p14Var.c = true;
                        float x = childAt.getX() + this.L.getX();
                        float y = childAt.getY() + this.L.getY();
                        f2 = childAt.getY();
                        float f3 = imageReceiver.Q0;
                        p14Var.d = f3;
                        f = 3.0f;
                        p14Var.e = imageReceiver.R0;
                        if (p14Var.i && (childAt instanceof bf2)) {
                            bf2 bf2Var2 = (bf2) childAt;
                            float f4 = (f() * cm.p) / 1.3f;
                            float f5 = f4 / 3.0f;
                            p14Var.d = f5;
                            p14Var.e = f5;
                            float timeX = bf2Var2.getTimeX() + x;
                            float f6 = f4 / 2.0f;
                            p14Var.a = Utilities.i(timeX - f6, cm.q.x - f4, 0.0f);
                            p14Var.b = (bf2Var2.getTimeY() + y) - f6;
                        } else {
                            boolean z = p14Var.h;
                            float f7 = x + imageReceiver.O0;
                            if (z) {
                                p14Var.a = f7;
                                p14Var.b = y + imageReceiver.P0;
                            } else {
                                float f8 = y + imageReceiver.P0;
                                float M = p14Var.m ? ((-f3) * 2.0f) + cm.M(24.0f) + f7 : (-cm.M(24.0f)) + f7;
                                float f9 = f8 - imageReceiver.Q0;
                                p14Var.a = M;
                                p14Var.b = f9;
                            }
                        }
                    }
                }
                if (!p14Var.c || p14Var.e + f2 < this.a.V9 || f2 > this.L.getMeasuredHeight() - this.a.hb) {
                    p14Var.n = true;
                }
                if (p14Var.h) {
                    float f10 = p14Var.e / 2.0f;
                    boolean z2 = ((float) this.L.getMeasuredHeight()) - f2 <= f10;
                    boolean z3 = (f2 - this.a.V9) + f10 <= 0.0f;
                    if (z2 || z3) {
                        p14Var.n = true;
                    }
                }
                if (p14Var.n) {
                    float f11 = p14Var.o;
                    if (f11 != 1.0f) {
                        float i3 = Utilities.i(f11 + 0.10666667f, 1.0f, 0.0f);
                        p14Var.o = i3;
                        p14Var.r.setAlpha(1.0f - i3);
                        this.a.p1.invalidate();
                    }
                }
            } else {
                f = 3.0f;
                g(p14Var);
            }
            boolean z4 = !p14Var.l && p14Var.n;
            if (!z4) {
                if (!p14Var.h || p14Var.i) {
                    tm tmVar = p14Var.j;
                    if (tmVar != null) {
                        float f12 = p14Var.a + p14Var.f;
                        float f13 = p14Var.b + p14Var.g;
                        float f14 = p14Var.d * f;
                        tmVar.e((int) f12, (int) f13, (int) (f12 + f14), (int) (f13 + f14));
                        p14Var.j.b(canvas);
                    } else {
                        ImageReceiver imageReceiver2 = p14Var.r;
                        float f15 = p14Var.a + p14Var.f;
                        float f16 = p14Var.b + p14Var.g;
                        float f17 = p14Var.d * f;
                        imageReceiver2.h0(f15, f16, f17, f17);
                        if (p14Var.m) {
                            p14Var.r.g(canvas);
                        } else {
                            canvas.save();
                            canvas.scale(-1.0f, 1.0f, p14Var.r.q(), p14Var.r.r());
                            p14Var.r.g(canvas);
                            canvas.restore();
                        }
                    }
                } else {
                    float f18 = p14Var.e;
                    float f19 = 1.49926f * f18;
                    float f20 = 0.0546875f * f19;
                    float f21 = (((f18 / 2.0f) + p14Var.b) - (f19 / 2.0f)) - (0.00279f * f19);
                    boolean z5 = p14Var.m;
                    ImageReceiver imageReceiver3 = p14Var.r;
                    float f22 = p14Var.a;
                    if (z5) {
                        imageReceiver3.h0(((f22 + p14Var.d) - f19) + f20, f21, f19, f19);
                    } else {
                        imageReceiver3.h0(f22 - f20, f21, f19, f19);
                    }
                    if (p14Var.m) {
                        p14Var.r.g(canvas);
                    } else {
                        canvas.save();
                        canvas.scale(-1.0f, 1.0f, p14Var.r.q(), p14Var.r.r());
                        p14Var.r.g(canvas);
                        canvas.restore();
                    }
                }
            }
            tm tmVar2 = p14Var.j;
            boolean c = tmVar2 != null ? tmVar2.c() : p14Var.l && p14Var.r.x() != null && p14Var.r.x().e0 >= p14Var.r.x().e[0] + (-2);
            if (p14Var.o == 1.0f || c || z4) {
                p14 p14Var2 = (p14) this.J.remove(i);
                if (p14Var.h && p14Var.r.x() != null) {
                    p14Var2.r.x().J(0, true, true);
                }
                p14Var2.r.J();
                tm tmVar3 = p14Var2.j;
                if (tmVar3 != null) {
                    tmVar3.d(this.K);
                }
                i--;
            } else if (p14Var.r.x() != null && p14Var.r.x().m0) {
                p14Var.l = true;
            } else if (p14Var.r.x() != null && !p14Var.r.x().m0) {
                p14Var.r.x().J(0, true, false);
                p14Var.r.x().start();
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
        v18.f(this.b).b(this, v18.A0);
        v18.f(this.b).b(this, v18.Y4);
        v18.f(this.b).b(this, 2);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.J;
            if (i >= arrayList.size()) {
                return;
            }
            ((p14) arrayList.get(i)).r.H();
            if (((p14) arrayList.get(i)).j != null) {
                ((p14) arrayList.get(i)).j.f(this.K);
            }
            i++;
        }
    }

    public final void j() {
        int i = 0;
        this.n = false;
        v18.f(this.b).n(this, v18.A0);
        v18.f(this.b).n(this, v18.Y4);
        v18.f(this.b).n(this, 2);
        while (true) {
            ArrayList arrayList = this.J;
            if (i >= arrayList.size()) {
                arrayList.clear();
                return;
            }
            ((p14) arrayList.get(i)).r.J();
            if (((p14) arrayList.get(i)).j != null) {
                ((p14) arrayList.get(i)).j.d(this.K);
            }
            i++;
        }
    }

    public final void k(bf2 bf2Var, zw1 zw1Var, boolean z) {
        if (zw1Var.B() || bf2Var.getMessageObject() == null || bf2Var.getMessageObject().f1() < 0) {
            return;
        }
        if (bf2Var.getMessageObject().a4() || zw1Var.f != null) {
            boolean z2 = false;
            boolean n = n(bf2Var, -1, z, false);
            if (z && n) {
                String Y1 = bf2Var.getMessageObject().Y1();
                if (!f34.a(Y1) && !"🍑".equals(Y1) && !"⚰".equals(Y1) && !bf2Var.getMessageObject().a4() && !bf2Var.getMessageObject().K2()) {
                    try {
                        bf2Var.performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                }
            }
            if (bf2Var.getMessageObject().a4() || bf2Var.getEffect() != null || (!z && bf2Var.getMessageObject().o != null)) {
                bf2Var.getMessageObject().R = false;
                bf2Var.getMessageObject().k.premiumEffectWasPlayed = true;
                zw1Var.getMessagesStorage().c2(this.M, bf2Var.getMessageObject().k);
                return;
            }
            Integer D1 = ep7.s1(this.b).D1(this.M, this.N);
            if ((D1 == null || D1.intValue() != 5) && this.I == null && n) {
                w41 w41Var = w41.x;
                if ((w41Var == null || !w41Var.m) && hwa.Z0 > 0 && ztc.h(this.b).e() != zw1Var.f.id) {
                    hwa.Z0--;
                    a.b.getSharedPreferences("mainconfig", 0).edit().putInt("emojiInteractionsHintCount", hwa.Z0).apply();
                    elb elbVar = new elb(zw1Var.getParentActivity(), null, 1, -1, bf2Var.getMessageObject().K2() ? bf2Var.getMessageObject().F0() : l47.d0(this.b).V(bf2Var.getMessageObject().Y1()), zw1Var.getResourceProvider());
                    elbVar.c.setVisibility(8);
                    elbVar.b.setText(m14.m(cm.V2(on6.a0("EmojiInteractionTapHint", null, 2131751136, zw1Var.f.first_name)), elbVar.b.getPaint().getFontMetricsInt(), false, null, 0));
                    elbVar.b.setTypeface(null);
                    elbVar.b.setMaxLines(3);
                    elbVar.b.setSingleLine(false);
                    a15 a15Var = new a15((Object) this, (Object) w41.g(zw1Var, elbVar, 2750), z2, (byte) 7);
                    this.I = a15Var;
                    cm.g3(a15Var, 1500L);
                }
            }
        }
    }

    public final void l(bf2 bf2Var) {
        ArrayList arrayList;
        ug7 messageObject = bf2Var.getMessageObject();
        if (messageObject.a4()) {
            return;
        }
        String Y1 = messageObject.Y1();
        if (Y1 == null) {
            Y1 = messageObject.k.message;
        }
        String p = p(Y1);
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
                l47.d0(this.b).n1(qy5.b(document), 2);
            }
        }
    }

    public final boolean n(bf2 bf2Var, int i, boolean z, boolean z2) {
        if (bf2Var == null || this.J.size() > 12) {
            return false;
        }
        ug7 messageObject = bf2Var.getMessageObject();
        if (bf2Var.getEffect() == null && !bf2Var.getPhotoImage().D()) {
            return false;
        }
        String Y1 = messageObject.Y1();
        if (Y1 == null) {
            Y1 = messageObject.k.message;
        }
        if (bf2Var.getEffect() == null && Y1 == null) {
            return false;
        }
        float f = bf2Var.getPhotoImage().R0;
        float f2 = bf2Var.getPhotoImage().Q0;
        if (bf2Var.getEffect() != null || (f > 0.0f && f2 > 0.0f)) {
            return d(p(Y1), bf2Var.getMessageObject().f1(), bf2Var.getMessageObject().F0(), messageObject, i, z, z2, f2, f, bf2Var.getMessageObject().T3());
        }
        return false;
    }

    public final void o(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, ug7 ug7Var) {
        zw1 zw1Var = this.a;
        if (zw1Var == null || ep7.s1(this.b).N3() || zw1Var.getParentActivity() == null) {
            return;
        }
        elb elbVar = new elb(this.K.getContext(), null, 1, -1, ug7Var.F0(), zw1Var.getResourceProvider());
        elbVar.b.setText(tL_messages_stickerSet.set.title);
        elbVar.c.setText(on6.M0(2131746556, null));
        u41 u41Var = new u41(zw1Var.getResourceProvider(), zw1Var.getParentActivity(), true);
        elbVar.setButton(u41Var);
        u41Var.b = new gj3(this, ug7Var, (byte) 28);
        u41Var.e(on6.M0(2131743082, null));
        w41 g = w41.g(zw1Var, elbVar, 2750);
        g.b = ug7Var.f1();
        g.j();
    }

    public void h() {
    }

    public void g(p14 p14Var) {
    }

    public q14(int i, FrameLayout frameLayout) {
        this.K = frameLayout;
        this.b = i;
    }
}
