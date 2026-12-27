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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class t24 implements a38 {
    public static final HashSet P = new HashSet();
    public static final HashSet Q;
    public g24 H;
    public z15 I;
    public final FrameLayout K;
    public final pt1 L;
    public final long M;
    public final long N;
    public HashMap O;
    public final rx1 a;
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

    public t24(rx1 rx1Var, FrameLayout frameLayout, pt1 pt1Var, int i, long j, long j2) {
        this.a = rx1Var;
        this.K = frameLayout;
        this.L = pt1Var;
        this.b = i;
        this.M = j;
        this.N = j2;
    }

    public static boolean a(wf2 wf2Var, float f, int i) {
        float r = wf2Var.getPhotoImage().r() + wf2Var.getY();
        return r > f && r < ((float) i);
    }

    public static int f() {
        float min;
        float f;
        if (an.S1()) {
            min = an.S0();
            f = 0.4f;
        } else {
            Point point = an.q;
            min = Math.min(point.x, point.y);
            f = 0.5f;
        }
        return (int) ((((int) (min * f)) * 2.0f) / an.p);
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
        TLRPC.TL_messages_stickerSet r0 = q57.e0(this.b).r0("EmojiAnimations");
        this.c = r0;
        if (r0 == null) {
            r0 = q57.e0(this.b).p0("EmojiAnimations");
            this.c = r0;
        }
        if (r0 == null) {
            q57.e0(this.b).f1("EmojiAnimations", false, true);
        }
        if (this.c != null) {
            HashMap hashMap = new HashMap();
            for (int i = 0; i < this.c.documents.size(); i++) {
                hashMap.put(Long.valueOf(this.c.documents.get(i).id), this.c.documents.get(i));
            }
            for (int i2 = 0; i2 < this.c.packs.size(); i2++) {
                o9c o9cVar = this.c.packs.get(i2);
                if (!Q.contains(o9cVar.emoticon) && o9cVar.documents.size() > 0) {
                    String str = o9cVar.emoticon;
                    HashSet hashSet = P;
                    hashSet.add(str);
                    ArrayList arrayList = new ArrayList();
                    String str2 = o9cVar.emoticon;
                    HashMap hashMap2 = this.e;
                    hashMap2.put(str2, arrayList);
                    for (int i3 = 0; i3 < o9cVar.documents.size(); i3++) {
                        arrayList.add((TLRPC.Document) hashMap.get(o9cVar.documents.get(i3)));
                    }
                    if (o9cVar.emoticon.equals("❤")) {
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
            ((s24) arrayList.get(i)).r.J();
            if (((s24) arrayList.get(i)).j != null) {
                ((s24) arrayList.get(i)).j.d(this.K);
            }
            i++;
        }
    }

    public final boolean d(String str, int i, TLRPC.Document document, vh7 vh7Var, int i2, boolean z, boolean z2, float f, float f2, boolean z3) {
        Random random;
        long j;
        TLRPC.Document document2;
        int abs;
        TLRPC.VideoSize J1;
        boolean z4;
        g24 g24Var;
        int i3 = i2;
        boolean z5 = vh7Var != null && vh7Var.h4();
        boolean z6 = (vh7Var == null || vh7Var.Q0() == null) ? false : true;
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
                            q51 q51Var = q51.x;
                            if (q51Var != null && q51Var.b == vh7Var.i1()) {
                                return false;
                            }
                            TLRPC.InputStickerSet n1 = vh7.n1(vh7Var.k);
                            TLRPC.TL_messages_stickerSet r0 = n1.short_name != null ? q57.e0(this.b).r0(n1.short_name) : null;
                            if (r0 == null) {
                                r0 = q57.e0(this.b).q0(n1.id);
                            }
                            if (r0 != null) {
                                o(r0, vh7Var);
                                return false;
                            }
                            j8d j8dVar = new j8d();
                            j8dVar.stickerset = n1;
                            ConnectionsManager.getInstance(this.b).sendRequest(j8dVar, new jn(this, vh7Var, (byte) 29));
                            return false;
                        }
                        if (i5 >= 4) {
                            return false;
                        }
                        Random random2 = this.h;
                        if (z6) {
                            TLRPC.TL_availableEffect Q0 = vh7Var.Q0();
                            TLRPC.messages_AvailableEffects G0 = kq7.w1(this.b).G0();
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
                                J1 = vh7.J1(document2);
                                z5 = J1 != null;
                            }
                            J1 = null;
                        } else {
                            random = random2;
                            j = 0;
                            if (z5) {
                                document2 = vh7Var.I0();
                                J1 = vh7.J1(vh7Var.I0());
                            } else {
                                if (vh7Var == null || !vh7Var.P2()) {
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
                                J1 = null;
                            }
                        }
                        if (document2 == null && J1 == null) {
                            return false;
                        }
                        s24 s24Var = new s24();
                        s24Var.h = z5;
                        s24Var.i = z6;
                        if (!z6) {
                            s24Var.f = ((random.nextInt() % 101) / 100.0f) * (f / 4.0f);
                            s24Var.g = ((random.nextInt() % 101) / 100.0f) * (f2 / 4.0f);
                        }
                        s24Var.p = i;
                        s24Var.q = document2;
                        s24Var.m = z3;
                        ImageReceiver imageReceiver = s24Var.r;
                        imageReceiver.x0 = true;
                        imageReceiver.w0 = z;
                        if (pxa.o() > 1) {
                            boolean z7 = a41.a;
                            z4 = false;
                        } else {
                            z4 = true;
                        }
                        int i9 = i3;
                        HashMap hashMap2 = this.f;
                        boolean z8 = z5;
                        if (J1 == null) {
                            int f3 = f();
                            boolean z9 = z4;
                            Integer num = (Integer) hashMap2.get(Long.valueOf(document2.id));
                            int intValue = (num == null ? 0 : num.intValue()) + 1;
                            hashMap2.put(Long.valueOf(document2.id), Integer.valueOf(intValue));
                            oz5 b = oz5.b(document2);
                            StringBuilder sb = new StringBuilder();
                            sb.append(intValue);
                            sb.append("_");
                            imageReceiver.y1 = ayb.j(sb, s24Var.p, "_");
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(f3);
                            sb2.append("_");
                            sb2.append(f3);
                            sb2.append(z9 ? "_pcache" : "");
                            s24Var.r.c0(b, sb2.toString(), null, "tgs", this.c, 1);
                            imageReceiver.k1 = new r24(this, s24Var, z, vh7Var);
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
                                imageReceiver.y1 = ayb.j(sb3, s24Var.p, "_");
                            }
                            s24Var.q = document2;
                            oz5 d = oz5.d(J1, document2);
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append(f4);
                            sb4.append("_");
                            sb4.append(f4);
                            sb4.append(z10 ? "_pcache" : "");
                            s24Var.r.c0(d, sb4.toString(), null, "tgs", this.c, 1);
                        }
                        imageReceiver.l0(ConnectionsManager.DEFAULT_DATACENTER_ID);
                        imageReceiver.L(0);
                        if (imageReceiver.x() != null) {
                            if (s24Var.h) {
                                imageReceiver.x().J(0, false, true);
                            }
                            imageReceiver.x().start();
                        }
                        arrayList2.add(s24Var);
                        imageReceiver.H();
                        FrameLayout frameLayout = this.K;
                        imageReceiver.o0(frameLayout);
                        frameLayout.invalidate();
                        if (z && !z8 && mfe.h(this.b).n != this.M) {
                            int i10 = this.r;
                            if (i10 != 0 && i10 != i && (g24Var = this.H) != null) {
                                an.r(g24Var);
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
                            g24 g24Var2 = this.H;
                            if (g24Var2 != null) {
                                an.r(g24Var2);
                                this.H = null;
                            }
                            g24 g24Var3 = new g24((Object) this, (byte) 1);
                            this.H = g24Var3;
                            an.i3(g24Var3, 500L);
                        }
                        if (!z2) {
                            return true;
                        }
                        kq7.w1(this.b).W4(11, 0, this.M, this.N, str);
                        return true;
                    }
                    if (((s24) arrayList2.get(i4)).p == i) {
                        i5++;
                        if (!z6 && (((s24) arrayList2.get(i4)).r.x() == null || ((s24) arrayList2.get(i4)).r.x().u())) {
                            return false;
                        }
                    }
                    if (((s24) arrayList2.get(i4)).q != null && document != null && ((s24) arrayList2.get(i4)).q.id == document.id) {
                        i6++;
                    }
                    i4++;
                }
            }
        }
        return false;
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Integer H1;
        if (i == e38.A0) {
            if ("EmojiAnimations".equals((String) objArr[0])) {
                b();
                return;
            }
            return;
        }
        int i3 = e38.c5;
        long j = this.M;
        if (i != i3) {
            if (i == 2 && (H1 = kq7.w1(this.b).H1(j, this.N)) != null && H1.intValue() == 5) {
                z15 z15Var = this.I;
                if (z15Var != null) {
                    an.r(z15Var);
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
                String str = tL_sendMessageEmojiInteraction.interaction.data;
                if (str != null) {
                    try {
                        JSONArray jSONArray = d6h.c(str).getJSONArray("a");
                        for (int i5 = 0; i5 < jSONArray.length(); i5++) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i5);
                            an.i3(new q24(this, i4, jSONObject.optInt("i", 1) - 1), (long) (jSONObject.optDouble("t", 0.0d) * 1000.0d));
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
        vh7 vh7Var;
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
            s24 s24Var = (s24) arrayList.get(i);
            if (this.a != null) {
                s24Var.c = false;
                int i2 = 0;
                while (true) {
                    if (i2 >= this.L.getChildCount()) {
                        f = 3.0f;
                        f2 = 0.0f;
                        break;
                    }
                    View childAt = this.L.getChildAt(i2);
                    if (childAt instanceof wf2) {
                        wf2 wf2Var = (wf2) childAt;
                        vh7Var = wf2Var.getMessageObject();
                        imageReceiver = wf2Var.getPhotoImage();
                    } else if (childAt instanceof zn1) {
                        zn1 zn1Var = (zn1) childAt;
                        vh7Var = zn1Var.getMessageObject();
                        imageReceiver = zn1Var.getPhotoImage();
                    } else {
                        vh7Var = null;
                        imageReceiver = null;
                    }
                    if (vh7Var == null || vh7Var.i1() != s24Var.p) {
                        i2++;
                    } else {
                        s24Var.c = true;
                        float x = childAt.getX() + this.L.getX();
                        float y = childAt.getY() + this.L.getY();
                        f2 = childAt.getY();
                        float f3 = imageReceiver.Q0;
                        s24Var.d = f3;
                        f = 3.0f;
                        s24Var.e = imageReceiver.R0;
                        if (s24Var.i && (childAt instanceof wf2)) {
                            wf2 wf2Var2 = (wf2) childAt;
                            float f4 = (f() * an.p) / 1.3f;
                            float f5 = f4 / 3.0f;
                            s24Var.d = f5;
                            s24Var.e = f5;
                            float timeX = wf2Var2.getTimeX() + x;
                            float f6 = f4 / 2.0f;
                            s24Var.a = Utilities.i(timeX - f6, an.q.x - f4, 0.0f);
                            s24Var.b = (wf2Var2.getTimeY() + y) - f6;
                        } else {
                            boolean z = s24Var.h;
                            float f7 = x + imageReceiver.O0;
                            if (z) {
                                s24Var.a = f7;
                                s24Var.b = y + imageReceiver.P0;
                            } else {
                                float f8 = y + imageReceiver.P0;
                                float M = s24Var.m ? ((-f3) * 2.0f) + an.M(24.0f) + f7 : (-an.M(24.0f)) + f7;
                                float f9 = f8 - imageReceiver.Q0;
                                s24Var.a = M;
                                s24Var.b = f9;
                            }
                        }
                    }
                }
                if (!s24Var.c || s24Var.e + f2 < this.a.Y9 || f2 > this.L.getMeasuredHeight() - this.a.kb) {
                    s24Var.n = true;
                }
                if (s24Var.h) {
                    float f10 = s24Var.e / 2.0f;
                    boolean z2 = ((float) this.L.getMeasuredHeight()) - f2 <= f10;
                    boolean z3 = (f2 - this.a.Y9) + f10 <= 0.0f;
                    if (z2 || z3) {
                        s24Var.n = true;
                    }
                }
                if (s24Var.n) {
                    float f11 = s24Var.o;
                    if (f11 != 1.0f) {
                        float i3 = Utilities.i(f11 + 0.10666667f, 1.0f, 0.0f);
                        s24Var.o = i3;
                        s24Var.r.setAlpha(1.0f - i3);
                        this.a.q1.invalidate();
                    }
                }
            } else {
                f = 3.0f;
                g(s24Var);
            }
            boolean z4 = !s24Var.l && s24Var.n;
            if (!z4) {
                if (!s24Var.h || s24Var.i) {
                    rn rnVar = s24Var.j;
                    if (rnVar != null) {
                        float f12 = s24Var.a + s24Var.f;
                        float f13 = s24Var.b + s24Var.g;
                        float f14 = s24Var.d * f;
                        rnVar.e((int) f12, (int) f13, (int) (f12 + f14), (int) (f13 + f14));
                        s24Var.j.b(canvas);
                    } else {
                        ImageReceiver imageReceiver2 = s24Var.r;
                        float f15 = s24Var.a + s24Var.f;
                        float f16 = s24Var.b + s24Var.g;
                        float f17 = s24Var.d * f;
                        imageReceiver2.h0(f15, f16, f17, f17);
                        if (s24Var.m) {
                            s24Var.r.g(canvas);
                        } else {
                            canvas.save();
                            canvas.scale(-1.0f, 1.0f, s24Var.r.q(), s24Var.r.r());
                            s24Var.r.g(canvas);
                            canvas.restore();
                        }
                    }
                } else {
                    float f18 = s24Var.e;
                    float f19 = 1.49926f * f18;
                    float f20 = 0.0546875f * f19;
                    float f21 = (((f18 / 2.0f) + s24Var.b) - (f19 / 2.0f)) - (0.00279f * f19);
                    boolean z5 = s24Var.m;
                    ImageReceiver imageReceiver3 = s24Var.r;
                    float f22 = s24Var.a;
                    if (z5) {
                        imageReceiver3.h0(((f22 + s24Var.d) - f19) + f20, f21, f19, f19);
                    } else {
                        imageReceiver3.h0(f22 - f20, f21, f19, f19);
                    }
                    if (s24Var.m) {
                        s24Var.r.g(canvas);
                    } else {
                        canvas.save();
                        canvas.scale(-1.0f, 1.0f, s24Var.r.q(), s24Var.r.r());
                        s24Var.r.g(canvas);
                        canvas.restore();
                    }
                }
            }
            rn rnVar2 = s24Var.j;
            boolean c = rnVar2 != null ? rnVar2.c() : s24Var.l && s24Var.r.x() != null && s24Var.r.x().e0 >= s24Var.r.x().e[0] + (-2);
            if (s24Var.o == 1.0f || c || z4) {
                s24 s24Var2 = (s24) this.J.remove(i);
                if (s24Var.h && s24Var.r.x() != null) {
                    s24Var2.r.x().J(0, true, true);
                }
                s24Var2.r.J();
                rn rnVar3 = s24Var2.j;
                if (rnVar3 != null) {
                    rnVar3.d(this.K);
                }
                i--;
            } else if (s24Var.r.x() != null && s24Var.r.x().m0) {
                s24Var.l = true;
            } else if (s24Var.r.x() != null && !s24Var.r.x().m0) {
                s24Var.r.x().J(0, true, false);
                s24Var.r.x().start();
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
        e38.f(this.b).b(this, e38.A0);
        e38.f(this.b).b(this, e38.c5);
        e38.f(this.b).b(this, 2);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.J;
            if (i >= arrayList.size()) {
                return;
            }
            ((s24) arrayList.get(i)).r.H();
            if (((s24) arrayList.get(i)).j != null) {
                ((s24) arrayList.get(i)).j.f(this.K);
            }
            i++;
        }
    }

    public final void j() {
        int i = 0;
        this.n = false;
        e38.f(this.b).n(this, e38.A0);
        e38.f(this.b).n(this, e38.c5);
        e38.f(this.b).n(this, 2);
        while (true) {
            ArrayList arrayList = this.J;
            if (i >= arrayList.size()) {
                arrayList.clear();
                return;
            }
            ((s24) arrayList.get(i)).r.J();
            if (((s24) arrayList.get(i)).j != null) {
                ((s24) arrayList.get(i)).j.d(this.K);
            }
            i++;
        }
    }

    public final void k(wf2 wf2Var, rx1 rx1Var, boolean z) {
        if (rx1Var.B() || wf2Var.getMessageObject() == null || wf2Var.getMessageObject().i1() < 0) {
            return;
        }
        if (wf2Var.getMessageObject().h4() || rx1Var.f != null) {
            boolean z2 = false;
            boolean n = n(wf2Var, -1, z, false);
            if (z && n) {
                String c2 = wf2Var.getMessageObject().c2();
                if (!i44.a(c2) && !"🍑".equals(c2) && !"⚰".equals(c2) && !wf2Var.getMessageObject().h4() && !wf2Var.getMessageObject().P2()) {
                    try {
                        wf2Var.performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                }
            }
            if (wf2Var.getMessageObject().h4() || wf2Var.getEffect() != null || (!z && wf2Var.getMessageObject().o != null)) {
                wf2Var.getMessageObject().R = false;
                wf2Var.getMessageObject().k.premiumEffectWasPlayed = true;
                rx1Var.getMessagesStorage().d2(this.M, wf2Var.getMessageObject().k);
                return;
            }
            Integer H1 = kq7.w1(this.b).H1(this.M, this.N);
            if ((H1 == null || H1.intValue() != 5) && this.I == null && n) {
                q51 q51Var = q51.x;
                if ((q51Var == null || !q51Var.m) && pxa.Z0 > 0 && mfe.h(this.b).e() != rx1Var.f.id) {
                    pxa.Z0--;
                    a.b.getSharedPreferences("mainconfig", 0).edit().putInt("emojiInteractionsHintCount", pxa.Z0).apply();
                    vmb vmbVar = new vmb(rx1Var.getParentActivity(), null, 1, -1, wf2Var.getMessageObject().P2() ? wf2Var.getMessageObject().I0() : q57.e0(this.b).W(wf2Var.getMessageObject().c2()), rx1Var.getResourceProvider());
                    vmbVar.c.setVisibility(8);
                    vmbVar.b.setText(p24.m(an.X2(qo6.a0("EmojiInteractionTapHint", null, 2131751100, rx1Var.f.first_name)), vmbVar.b.getPaint().getFontMetricsInt(), false, null, 0));
                    vmbVar.b.setTypeface(null);
                    vmbVar.b.setMaxLines(3);
                    vmbVar.b.setSingleLine(false);
                    z15 z15Var = new z15((Object) this, (Object) q51.g(rx1Var, vmbVar, 2750), z2, (byte) 7);
                    this.I = z15Var;
                    an.i3(z15Var, 1500L);
                }
            }
        }
    }

    public final void l(wf2 wf2Var) {
        ArrayList arrayList;
        vh7 messageObject = wf2Var.getMessageObject();
        if (messageObject.h4()) {
            return;
        }
        String c2 = messageObject.c2();
        if (c2 == null) {
            c2 = messageObject.k.message;
        }
        String p = p(c2);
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
                q57.e0(this.b).o1(oz5.b(document), 2);
            }
        }
    }

    public final boolean n(wf2 wf2Var, int i, boolean z, boolean z2) {
        if (wf2Var == null || this.J.size() > 12) {
            return false;
        }
        vh7 messageObject = wf2Var.getMessageObject();
        if (wf2Var.getEffect() == null && !wf2Var.getPhotoImage().D()) {
            return false;
        }
        String c2 = messageObject.c2();
        if (c2 == null) {
            c2 = messageObject.k.message;
        }
        if (wf2Var.getEffect() == null && c2 == null) {
            return false;
        }
        float f = wf2Var.getPhotoImage().R0;
        float f2 = wf2Var.getPhotoImage().Q0;
        if (wf2Var.getEffect() != null || (f > 0.0f && f2 > 0.0f)) {
            return d(p(c2), wf2Var.getMessageObject().i1(), wf2Var.getMessageObject().I0(), messageObject, i, z, z2, f2, f, wf2Var.getMessageObject().a4());
        }
        return false;
    }

    public final void o(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, vh7 vh7Var) {
        rx1 rx1Var = this.a;
        if (rx1Var == null || kq7.w1(this.b).T3() || rx1Var.getParentActivity() == null) {
            return;
        }
        vmb vmbVar = new vmb(this.K.getContext(), null, 1, -1, vh7Var.I0(), rx1Var.getResourceProvider());
        vmbVar.b.setText(tL_messages_stickerSet.set.title);
        vmbVar.c.setText(qo6.M0(2131746514, null));
        o51 o51Var = new o51(rx1Var.getResourceProvider(), rx1Var.getParentActivity(), true);
        vmbVar.setButton(o51Var);
        o51Var.b = new uj3(this, vh7Var, (byte) 29);
        o51Var.e(qo6.M0(2131743009, null));
        q51 g = q51.g(rx1Var, vmbVar, 2750);
        g.b = vh7Var.i1();
        g.j();
    }

    public void h() {
    }

    public void g(s24 s24Var) {
    }

    public t24(int i, FrameLayout frameLayout) {
        this.K = frameLayout;
        this.b = i;
    }
}
