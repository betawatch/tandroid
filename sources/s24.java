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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class s24 implements m28 {
    public static final HashSet P = new HashSet();
    public static final HashSet Q;
    public f24 H;
    public y15 I;
    public final FrameLayout K;
    public final ot1 L;
    public final long M;
    public final long N;
    public HashMap O;
    public final qx1 a;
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

    public s24(qx1 qx1Var, FrameLayout frameLayout, ot1 ot1Var, int i, long j, long j2) {
        this.a = qx1Var;
        this.K = frameLayout;
        this.L = ot1Var;
        this.b = i;
        this.M = j;
        this.N = j2;
    }

    public static boolean a(vf2 vf2Var, float f, int i) {
        float r = vf2Var.getPhotoImage().r() + vf2Var.getY();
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
        TLRPC.TL_messages_stickerSet r0 = c57.e0(this.b).r0("EmojiAnimations");
        this.c = r0;
        if (r0 == null) {
            r0 = c57.e0(this.b).p0("EmojiAnimations");
            this.c = r0;
        }
        if (r0 == null) {
            c57.e0(this.b).f1("EmojiAnimations", false, true);
        }
        if (this.c != null) {
            HashMap hashMap = new HashMap();
            for (int i = 0; i < this.c.documents.size(); i++) {
                hashMap.put(Long.valueOf(this.c.documents.get(i).id), this.c.documents.get(i));
            }
            for (int i2 = 0; i2 < this.c.packs.size(); i2++) {
                g8c g8cVar = this.c.packs.get(i2);
                if (!Q.contains(g8cVar.emoticon) && g8cVar.documents.size() > 0) {
                    String str = g8cVar.emoticon;
                    HashSet hashSet = P;
                    hashSet.add(str);
                    ArrayList arrayList = new ArrayList();
                    String str2 = g8cVar.emoticon;
                    HashMap hashMap2 = this.e;
                    hashMap2.put(str2, arrayList);
                    for (int i3 = 0; i3 < g8cVar.documents.size(); i3++) {
                        arrayList.add((TLRPC.Document) hashMap.get(g8cVar.documents.get(i3)));
                    }
                    if (g8cVar.emoticon.equals("❤")) {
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
            ((r24) arrayList.get(i)).r.J();
            if (((r24) arrayList.get(i)).j != null) {
                ((r24) arrayList.get(i)).j.d(this.K);
            }
            i++;
        }
    }

    public final boolean d(String str, int i, TLRPC.Document document, hh7 hh7Var, int i2, boolean z, boolean z2, float f, float f2, boolean z3) {
        Random random;
        long j;
        TLRPC.Document document2;
        int abs;
        TLRPC.VideoSize J1;
        boolean z4;
        f24 f24Var;
        int i3 = i2;
        boolean z5 = hh7Var != null && hh7Var.h4();
        boolean z6 = (hh7Var == null || hh7Var.Q0() == null) ? false : true;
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
                            p51 p51Var = p51.x;
                            if (p51Var != null && p51Var.b == hh7Var.i1()) {
                                return false;
                            }
                            TLRPC.InputStickerSet n1 = hh7.n1(hh7Var.k);
                            TLRPC.TL_messages_stickerSet r0 = n1.short_name != null ? c57.e0(this.b).r0(n1.short_name) : null;
                            if (r0 == null) {
                                r0 = c57.e0(this.b).q0(n1.id);
                            }
                            if (r0 != null) {
                                o(r0, hh7Var);
                                return false;
                            }
                            z6d z6dVar = new z6d();
                            z6dVar.stickerset = n1;
                            ConnectionsManager.getInstance(this.b).sendRequest(z6dVar, new jn(this, hh7Var, (byte) 29));
                            return false;
                        }
                        if (i5 >= 4) {
                            return false;
                        }
                        Random random2 = this.h;
                        if (z6) {
                            TLRPC.TL_availableEffect Q0 = hh7Var.Q0();
                            TLRPC.messages_AvailableEffects G0 = wp7.w1(this.b).G0();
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
                                J1 = hh7.J1(document2);
                                z5 = J1 != null;
                            }
                            J1 = null;
                        } else {
                            random = random2;
                            j = 0;
                            if (z5) {
                                document2 = hh7Var.I0();
                                J1 = hh7.J1(hh7Var.I0());
                            } else {
                                if (hh7Var == null || !hh7Var.P2()) {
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
                        r24 r24Var = new r24();
                        r24Var.h = z5;
                        r24Var.i = z6;
                        if (!z6) {
                            r24Var.f = ((random.nextInt() % 101) / 100.0f) * (f / 4.0f);
                            r24Var.g = ((random.nextInt() % 101) / 100.0f) * (f2 / 4.0f);
                        }
                        r24Var.p = i;
                        r24Var.q = document2;
                        r24Var.m = z3;
                        ImageReceiver imageReceiver = r24Var.r;
                        imageReceiver.x0 = true;
                        imageReceiver.w0 = z;
                        if (pwa.o() > 1) {
                            boolean z7 = z31.a;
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
                            mz5 b = mz5.b(document2);
                            StringBuilder sb = new StringBuilder();
                            sb.append(intValue);
                            sb.append("_");
                            imageReceiver.y1 = uwb.j(sb, r24Var.p, "_");
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(f3);
                            sb2.append("_");
                            sb2.append(f3);
                            sb2.append(z9 ? "_pcache" : "");
                            r24Var.r.c0(b, sb2.toString(), null, "tgs", this.c, 1);
                            imageReceiver.k1 = new q24(this, r24Var, z, hh7Var);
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
                                imageReceiver.y1 = uwb.j(sb3, r24Var.p, "_");
                            }
                            r24Var.q = document2;
                            mz5 d = mz5.d(J1, document2);
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append(f4);
                            sb4.append("_");
                            sb4.append(f4);
                            sb4.append(z10 ? "_pcache" : "");
                            r24Var.r.c0(d, sb4.toString(), null, "tgs", this.c, 1);
                        }
                        imageReceiver.l0(ConnectionsManager.DEFAULT_DATACENTER_ID);
                        imageReceiver.L(0);
                        if (imageReceiver.x() != null) {
                            if (r24Var.h) {
                                imageReceiver.x().J(0, false, true);
                            }
                            imageReceiver.x().start();
                        }
                        arrayList2.add(r24Var);
                        imageReceiver.H();
                        FrameLayout frameLayout = this.K;
                        imageReceiver.o0(frameLayout);
                        frameLayout.invalidate();
                        if (z && !z8 && aee.h(this.b).n != this.M) {
                            int i10 = this.r;
                            if (i10 != 0 && i10 != i && (f24Var = this.H) != null) {
                                an.r(f24Var);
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
                            f24 f24Var2 = this.H;
                            if (f24Var2 != null) {
                                an.r(f24Var2);
                                this.H = null;
                            }
                            f24 f24Var3 = new f24((Object) this, (byte) 1);
                            this.H = f24Var3;
                            an.i3(f24Var3, 500L);
                        }
                        if (!z2) {
                            return true;
                        }
                        wp7.w1(this.b).W4(11, 0, this.M, this.N, str);
                        return true;
                    }
                    if (((r24) arrayList2.get(i4)).p == i) {
                        i5++;
                        if (!z6 && (((r24) arrayList2.get(i4)).r.x() == null || ((r24) arrayList2.get(i4)).r.x().u())) {
                            return false;
                        }
                    }
                    if (((r24) arrayList2.get(i4)).q != null && document != null && ((r24) arrayList2.get(i4)).q.id == document.id) {
                        i6++;
                    }
                    i4++;
                }
            }
        }
        return false;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Integer H1;
        if (i == q28.A0) {
            if ("EmojiAnimations".equals((String) objArr[0])) {
                b();
                return;
            }
            return;
        }
        int i3 = q28.c5;
        long j = this.M;
        if (i != i3) {
            if (i == 2 && (H1 = wp7.w1(this.b).H1(j, this.N)) != null && H1.intValue() == 5) {
                y15 y15Var = this.I;
                if (y15Var != null) {
                    an.r(y15Var);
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
                        JSONArray jSONArray = p4h.c(str).getJSONArray("a");
                        for (int i5 = 0; i5 < jSONArray.length(); i5++) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i5);
                            an.i3(new p24(this, i4, jSONObject.optInt("i", 1) - 1), (long) (jSONObject.optDouble("t", 0.0d) * 1000.0d));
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
        hh7 hh7Var;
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
            r24 r24Var = (r24) arrayList.get(i);
            if (this.a != null) {
                r24Var.c = false;
                int i2 = 0;
                while (true) {
                    if (i2 >= this.L.getChildCount()) {
                        f = 3.0f;
                        f2 = 0.0f;
                        break;
                    }
                    View childAt = this.L.getChildAt(i2);
                    if (childAt instanceof vf2) {
                        vf2 vf2Var = (vf2) childAt;
                        hh7Var = vf2Var.getMessageObject();
                        imageReceiver = vf2Var.getPhotoImage();
                    } else if (childAt instanceof yn1) {
                        yn1 yn1Var = (yn1) childAt;
                        hh7Var = yn1Var.getMessageObject();
                        imageReceiver = yn1Var.getPhotoImage();
                    } else {
                        hh7Var = null;
                        imageReceiver = null;
                    }
                    if (hh7Var == null || hh7Var.i1() != r24Var.p) {
                        i2++;
                    } else {
                        r24Var.c = true;
                        float x = childAt.getX() + this.L.getX();
                        float y = childAt.getY() + this.L.getY();
                        f2 = childAt.getY();
                        float f3 = imageReceiver.Q0;
                        r24Var.d = f3;
                        f = 3.0f;
                        r24Var.e = imageReceiver.R0;
                        if (r24Var.i && (childAt instanceof vf2)) {
                            vf2 vf2Var2 = (vf2) childAt;
                            float f4 = (f() * an.p) / 1.3f;
                            float f5 = f4 / 3.0f;
                            r24Var.d = f5;
                            r24Var.e = f5;
                            float timeX = vf2Var2.getTimeX() + x;
                            float f6 = f4 / 2.0f;
                            r24Var.a = Utilities.i(timeX - f6, an.q.x - f4, 0.0f);
                            r24Var.b = (vf2Var2.getTimeY() + y) - f6;
                        } else {
                            boolean z = r24Var.h;
                            float f7 = x + imageReceiver.O0;
                            if (z) {
                                r24Var.a = f7;
                                r24Var.b = y + imageReceiver.P0;
                            } else {
                                float f8 = y + imageReceiver.P0;
                                float M = r24Var.m ? ((-f3) * 2.0f) + an.M(24.0f) + f7 : (-an.M(24.0f)) + f7;
                                float f9 = f8 - imageReceiver.Q0;
                                r24Var.a = M;
                                r24Var.b = f9;
                            }
                        }
                    }
                }
                if (!r24Var.c || r24Var.e + f2 < this.a.Y9 || f2 > this.L.getMeasuredHeight() - this.a.kb) {
                    r24Var.n = true;
                }
                if (r24Var.h) {
                    float f10 = r24Var.e / 2.0f;
                    boolean z2 = ((float) this.L.getMeasuredHeight()) - f2 <= f10;
                    boolean z3 = (f2 - this.a.Y9) + f10 <= 0.0f;
                    if (z2 || z3) {
                        r24Var.n = true;
                    }
                }
                if (r24Var.n) {
                    float f11 = r24Var.o;
                    if (f11 != 1.0f) {
                        float i3 = Utilities.i(f11 + 0.10666667f, 1.0f, 0.0f);
                        r24Var.o = i3;
                        r24Var.r.setAlpha(1.0f - i3);
                        this.a.q1.invalidate();
                    }
                }
            } else {
                f = 3.0f;
                g(r24Var);
            }
            boolean z4 = !r24Var.l && r24Var.n;
            if (!z4) {
                if (!r24Var.h || r24Var.i) {
                    rn rnVar = r24Var.j;
                    if (rnVar != null) {
                        float f12 = r24Var.a + r24Var.f;
                        float f13 = r24Var.b + r24Var.g;
                        float f14 = r24Var.d * f;
                        rnVar.e((int) f12, (int) f13, (int) (f12 + f14), (int) (f13 + f14));
                        r24Var.j.b(canvas);
                    } else {
                        ImageReceiver imageReceiver2 = r24Var.r;
                        float f15 = r24Var.a + r24Var.f;
                        float f16 = r24Var.b + r24Var.g;
                        float f17 = r24Var.d * f;
                        imageReceiver2.h0(f15, f16, f17, f17);
                        if (r24Var.m) {
                            r24Var.r.g(canvas);
                        } else {
                            canvas.save();
                            canvas.scale(-1.0f, 1.0f, r24Var.r.q(), r24Var.r.r());
                            r24Var.r.g(canvas);
                            canvas.restore();
                        }
                    }
                } else {
                    float f18 = r24Var.e;
                    float f19 = 1.49926f * f18;
                    float f20 = 0.0546875f * f19;
                    float f21 = (((f18 / 2.0f) + r24Var.b) - (f19 / 2.0f)) - (0.00279f * f19);
                    boolean z5 = r24Var.m;
                    ImageReceiver imageReceiver3 = r24Var.r;
                    float f22 = r24Var.a;
                    if (z5) {
                        imageReceiver3.h0(((f22 + r24Var.d) - f19) + f20, f21, f19, f19);
                    } else {
                        imageReceiver3.h0(f22 - f20, f21, f19, f19);
                    }
                    if (r24Var.m) {
                        r24Var.r.g(canvas);
                    } else {
                        canvas.save();
                        canvas.scale(-1.0f, 1.0f, r24Var.r.q(), r24Var.r.r());
                        r24Var.r.g(canvas);
                        canvas.restore();
                    }
                }
            }
            rn rnVar2 = r24Var.j;
            boolean c = rnVar2 != null ? rnVar2.c() : r24Var.l && r24Var.r.x() != null && r24Var.r.x().e0 >= r24Var.r.x().e[0] + (-2);
            if (r24Var.o == 1.0f || c || z4) {
                r24 r24Var2 = (r24) this.J.remove(i);
                if (r24Var.h && r24Var.r.x() != null) {
                    r24Var2.r.x().J(0, true, true);
                }
                r24Var2.r.J();
                rn rnVar3 = r24Var2.j;
                if (rnVar3 != null) {
                    rnVar3.d(this.K);
                }
                i--;
            } else if (r24Var.r.x() != null && r24Var.r.x().m0) {
                r24Var.l = true;
            } else if (r24Var.r.x() != null && !r24Var.r.x().m0) {
                r24Var.r.x().J(0, true, false);
                r24Var.r.x().start();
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
        q28.f(this.b).b(this, q28.A0);
        q28.f(this.b).b(this, q28.c5);
        q28.f(this.b).b(this, 2);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.J;
            if (i >= arrayList.size()) {
                return;
            }
            ((r24) arrayList.get(i)).r.H();
            if (((r24) arrayList.get(i)).j != null) {
                ((r24) arrayList.get(i)).j.f(this.K);
            }
            i++;
        }
    }

    public final void j() {
        int i = 0;
        this.n = false;
        q28.f(this.b).n(this, q28.A0);
        q28.f(this.b).n(this, q28.c5);
        q28.f(this.b).n(this, 2);
        while (true) {
            ArrayList arrayList = this.J;
            if (i >= arrayList.size()) {
                arrayList.clear();
                return;
            }
            ((r24) arrayList.get(i)).r.J();
            if (((r24) arrayList.get(i)).j != null) {
                ((r24) arrayList.get(i)).j.d(this.K);
            }
            i++;
        }
    }

    public final void k(vf2 vf2Var, qx1 qx1Var, boolean z) {
        if (qx1Var.B() || vf2Var.getMessageObject() == null || vf2Var.getMessageObject().i1() < 0) {
            return;
        }
        if (vf2Var.getMessageObject().h4() || qx1Var.f != null) {
            boolean z2 = false;
            boolean n = n(vf2Var, -1, z, false);
            if (z && n) {
                String c2 = vf2Var.getMessageObject().c2();
                if (!h44.a(c2) && !"🍑".equals(c2) && !"⚰".equals(c2) && !vf2Var.getMessageObject().h4() && !vf2Var.getMessageObject().P2()) {
                    try {
                        vf2Var.performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                }
            }
            if (vf2Var.getMessageObject().h4() || vf2Var.getEffect() != null || (!z && vf2Var.getMessageObject().o != null)) {
                vf2Var.getMessageObject().R = false;
                vf2Var.getMessageObject().k.premiumEffectWasPlayed = true;
                qx1Var.getMessagesStorage().d2(this.M, vf2Var.getMessageObject().k);
                return;
            }
            Integer H1 = wp7.w1(this.b).H1(this.M, this.N);
            if ((H1 == null || H1.intValue() != 5) && this.I == null && n) {
                p51 p51Var = p51.x;
                if ((p51Var == null || !p51Var.m) && pwa.Z0 > 0 && aee.h(this.b).e() != qx1Var.f.id) {
                    pwa.Z0--;
                    a.b.getSharedPreferences("mainconfig", 0).edit().putInt("emojiInteractionsHintCount", pwa.Z0).apply();
                    wlb wlbVar = new wlb(qx1Var.getParentActivity(), null, 1, -1, vf2Var.getMessageObject().P2() ? vf2Var.getMessageObject().I0() : c57.e0(this.b).W(vf2Var.getMessageObject().c2()), qx1Var.getResourceProvider());
                    wlbVar.c.setVisibility(8);
                    wlbVar.b.setText(o24.m(an.X2(oo6.a0("EmojiInteractionTapHint", null, 2131751100, qx1Var.f.first_name)), wlbVar.b.getPaint().getFontMetricsInt(), false, null, 0));
                    wlbVar.b.setTypeface(null);
                    wlbVar.b.setMaxLines(3);
                    wlbVar.b.setSingleLine(false);
                    y15 y15Var = new y15((Object) this, (Object) p51.g(qx1Var, wlbVar, 2750), z2, (byte) 7);
                    this.I = y15Var;
                    an.i3(y15Var, 1500L);
                }
            }
        }
    }

    public final void l(vf2 vf2Var) {
        ArrayList arrayList;
        hh7 messageObject = vf2Var.getMessageObject();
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
                c57.e0(this.b).o1(mz5.b(document), 2);
            }
        }
    }

    public final boolean n(vf2 vf2Var, int i, boolean z, boolean z2) {
        if (vf2Var == null || this.J.size() > 12) {
            return false;
        }
        hh7 messageObject = vf2Var.getMessageObject();
        if (vf2Var.getEffect() == null && !vf2Var.getPhotoImage().D()) {
            return false;
        }
        String c2 = messageObject.c2();
        if (c2 == null) {
            c2 = messageObject.k.message;
        }
        if (vf2Var.getEffect() == null && c2 == null) {
            return false;
        }
        float f = vf2Var.getPhotoImage().R0;
        float f2 = vf2Var.getPhotoImage().Q0;
        if (vf2Var.getEffect() != null || (f > 0.0f && f2 > 0.0f)) {
            return d(p(c2), vf2Var.getMessageObject().i1(), vf2Var.getMessageObject().I0(), messageObject, i, z, z2, f2, f, vf2Var.getMessageObject().a4());
        }
        return false;
    }

    public final void o(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, hh7 hh7Var) {
        qx1 qx1Var = this.a;
        if (qx1Var == null || wp7.w1(this.b).T3() || qx1Var.getParentActivity() == null) {
            return;
        }
        wlb wlbVar = new wlb(this.K.getContext(), null, 1, -1, hh7Var.I0(), qx1Var.getResourceProvider());
        wlbVar.b.setText(tL_messages_stickerSet.set.title);
        wlbVar.c.setText(oo6.M0(2131746514, null));
        n51 n51Var = new n51(qx1Var.getResourceProvider(), qx1Var.getParentActivity(), true);
        wlbVar.setButton(n51Var);
        n51Var.b = new tj3(this, hh7Var, (byte) 29);
        n51Var.e(oo6.M0(2131743009, null));
        p51 g = p51.g(qx1Var, wlbVar, 2750);
        g.b = hh7Var.i1();
        g.j();
    }

    public void h() {
    }

    public void g(r24 r24Var) {
    }

    public s24(int i, FrameLayout frameLayout) {
        this.K = frameLayout;
        this.b = i;
    }
}
