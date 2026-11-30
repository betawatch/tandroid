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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class fw3 implements hq7 {
    public static final HashSet M = new HashSet();
    public static final HashSet N;
    public lh3 E;
    public zt4 F;
    public final FrameLayout H;
    public final yq1 I;
    public final long J;
    public final long K;
    public HashMap L;
    public final cv1 a;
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
    public final ArrayList G = new ArrayList();

    static {
        HashSet hashSet = new HashSet();
        N = hashSet;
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

    public fw3(cv1 cv1Var, FrameLayout frameLayout, yq1 yq1Var, int i, long j, long j2) {
        this.a = cv1Var;
        this.H = frameLayout;
        this.I = yq1Var;
        this.b = i;
        this.J = j;
        this.K = j2;
    }

    public static boolean a(fc2 fc2Var, float f, int i) {
        float s = fc2Var.getPhotoImage().s() + fc2Var.getY();
        return s > f && s < ((float) i);
    }

    public static int f() {
        float min;
        float f;
        if (hl.P1()) {
            min = hl.Q0();
            f = 0.4f;
        } else {
            Point point = hl.q;
            min = Math.min(point.x, point.y);
            f = 0.5f;
        }
        return (int) ((((int) (min * f)) * 2.0f) / hl.p);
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
        TLRPC.TL_messages_stickerSet q0 = qu6.d0(this.b).q0("EmojiAnimations");
        this.c = q0;
        if (q0 == null) {
            q0 = qu6.d0(this.b).o0("EmojiAnimations");
            this.c = q0;
        }
        if (q0 == null) {
            qu6.d0(this.b).e1("EmojiAnimations", false, true);
        }
        if (this.c != null) {
            HashMap hashMap = new HashMap();
            for (int i = 0; i < this.c.documents.size(); i++) {
                hashMap.put(Long.valueOf(this.c.documents.get(i).id), this.c.documents.get(i));
            }
            for (int i2 = 0; i2 < this.c.packs.size(); i2++) {
                TLRPC.TL_stickerPack tL_stickerPack = this.c.packs.get(i2);
                if (!N.contains(tL_stickerPack.emoticon) && tL_stickerPack.documents.size() > 0) {
                    String str = tL_stickerPack.emoticon;
                    HashSet hashSet = M;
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
            ArrayList arrayList = this.G;
            if (i >= arrayList.size()) {
                arrayList.clear();
                return;
            }
            ((ew3) arrayList.get(i)).r.K();
            if (((ew3) arrayList.get(i)).j != null) {
                ((ew3) arrayList.get(i)).j.d(this.H);
            }
            i++;
        }
    }

    public final boolean d(String str, int i, TLRPC.Document document, a77 a77Var, int i2, boolean z, boolean z2, float f, float f2, boolean z3) {
        Random random;
        long j;
        TLRPC.Document document2;
        int abs;
        TLRPC.VideoSize F1;
        boolean z4;
        lh3 lh3Var;
        int i3 = i2;
        boolean z5 = a77Var != null && a77Var.V3();
        boolean z6 = (a77Var == null || a77Var.M0() == null) ? false : true;
        if (z6 || z5 || M.contains(str)) {
            ArrayList arrayList = (ArrayList) this.e.get(str);
            if (z6 || ((arrayList != null && !arrayList.isEmpty()) || z5)) {
                int i4 = 0;
                int i5 = 0;
                int i6 = 0;
                while (true) {
                    ArrayList arrayList2 = this.G;
                    if (i4 >= arrayList2.size()) {
                        if (z && z5 && i5 > 0) {
                            w21 w21Var = w21.x;
                            if (w21Var != null && w21Var.b == a77Var.e1()) {
                                return false;
                            }
                            TLRPC.InputStickerSet j1 = a77.j1(a77Var.k);
                            TLRPC.TL_messages_stickerSet q0 = j1.short_name != null ? qu6.d0(this.b).q0(j1.short_name) : null;
                            if (q0 == null) {
                                q0 = qu6.d0(this.b).p0(j1.id);
                            }
                            if (q0 != null) {
                                o(q0, a77Var);
                                return false;
                            }
                            TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
                            tL_messages_getStickerSet.stickerset = j1;
                            ConnectionsManager.getInstance(this.b).sendRequest(tL_messages_getStickerSet, new ql(this, a77Var, (byte) 29));
                            return false;
                        }
                        if (i5 >= 4) {
                            return false;
                        }
                        Random random2 = this.h;
                        if (z6) {
                            TLRPC.TL_availableEffect M0 = a77Var.M0();
                            TLRPC.messages_AvailableEffects E0 = ef7.s1(this.b).E0();
                            if (E0 == null) {
                                return false;
                            }
                            j = 0;
                            long j2 = M0.effect_animation_id;
                            if (j2 == 0) {
                                j2 = M0.effect_sticker_id;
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
                            if (M0.effect_sticker_id != 0) {
                                F1 = a77.F1(document2);
                                z5 = F1 != null;
                            }
                            F1 = null;
                        } else {
                            random = random2;
                            j = 0;
                            if (z5) {
                                document2 = a77Var.F0();
                                F1 = a77.F1(a77Var.F0());
                            } else {
                                if (a77Var == null || !a77Var.F2()) {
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
                                                HashMap hashMap = this.L;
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
                                F1 = null;
                            }
                        }
                        if (document2 == null && F1 == null) {
                            return false;
                        }
                        ew3 ew3Var = new ew3();
                        ew3Var.h = z5;
                        ew3Var.i = z6;
                        if (!z6) {
                            ew3Var.f = ((random.nextInt() % 101) / 100.0f) * (f / 4.0f);
                            ew3Var.g = ((random.nextInt() % 101) / 100.0f) * (f2 / 4.0f);
                        }
                        ew3Var.p = i;
                        ew3Var.q = document2;
                        ew3Var.m = z3;
                        ImageReceiver imageReceiver = ew3Var.r;
                        imageReceiver.u0 = true;
                        imageReceiver.t0 = z;
                        if (qia.o() > 1) {
                            boolean z7 = g11.a;
                            z4 = false;
                        } else {
                            z4 = true;
                        }
                        int i9 = i3;
                        HashMap hashMap2 = this.f;
                        boolean z8 = z5;
                        if (F1 == null) {
                            int f3 = f();
                            boolean z9 = z4;
                            Integer num = (Integer) hashMap2.get(Long.valueOf(document2.id));
                            int intValue = (num == null ? 0 : num.intValue()) + 1;
                            hashMap2.put(Long.valueOf(document2.id), Integer.valueOf(intValue));
                            mp5 b = mp5.b(document2);
                            StringBuilder sb = new StringBuilder();
                            sb.append(intValue);
                            sb.append("_");
                            imageReceiver.w1 = jl9.k(sb, ew3Var.p, "_");
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(f3);
                            sb2.append("_");
                            sb2.append(f3);
                            sb2.append(z9 ? "_pcache" : "");
                            ew3Var.r.d0(b, sb2.toString(), null, "tgs", this.c, 1);
                            imageReceiver.h1 = new dw3(this, ew3Var, z, a77Var);
                            if (imageReceiver.y() != null) {
                                imageReceiver.y().I(0, false, true);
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
                                imageReceiver.w1 = jl9.k(sb3, ew3Var.p, "_");
                            }
                            ew3Var.q = document2;
                            mp5 d = mp5.d(F1, document2);
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append(f4);
                            sb4.append("_");
                            sb4.append(f4);
                            sb4.append(z10 ? "_pcache" : "");
                            ew3Var.r.d0(d, sb4.toString(), null, "tgs", this.c, 1);
                        }
                        imageReceiver.m0(ConnectionsManager.DEFAULT_DATACENTER_ID);
                        imageReceiver.M(0);
                        if (imageReceiver.y() != null) {
                            if (ew3Var.h) {
                                imageReceiver.y().I(0, false, true);
                            }
                            imageReceiver.y().start();
                        }
                        arrayList2.add(ew3Var);
                        imageReceiver.I();
                        FrameLayout frameLayout = this.H;
                        imageReceiver.p0(frameLayout);
                        frameLayout.invalidate();
                        if (z && !z8 && wec.h(this.b).n != this.J) {
                            int i10 = this.r;
                            if (i10 != 0 && i10 != i && (lh3Var = this.E) != null) {
                                hl.r(lh3Var);
                                this.E.run();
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
                            lh3 lh3Var2 = this.E;
                            if (lh3Var2 != null) {
                                hl.r(lh3Var2);
                                this.E = null;
                            }
                            lh3 lh3Var3 = new lh3(this, (byte) 27);
                            this.E = lh3Var3;
                            hl.e3(lh3Var3, 500L);
                        }
                        if (!z2) {
                            return true;
                        }
                        ef7.s1(this.b).P4(11, 0, this.J, this.K, str);
                        return true;
                    }
                    if (((ew3) arrayList2.get(i4)).p == i) {
                        i5++;
                        if (!z6 && (((ew3) arrayList2.get(i4)).r.y() == null || ((ew3) arrayList2.get(i4)).r.y().t())) {
                            return false;
                        }
                    }
                    if (((ew3) arrayList2.get(i4)).q != null && document != null && ((ew3) arrayList2.get(i4)).q.id == document.id) {
                        i6++;
                    }
                    i4++;
                }
            }
        }
        return false;
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Integer D1;
        if (i == lq7.y0) {
            if ("EmojiAnimations".equals((String) objArr[0])) {
                b();
                return;
            }
            return;
        }
        int i3 = lq7.W4;
        long j = this.J;
        if (i != i3) {
            if (i == 2 && (D1 = ef7.s1(this.b).D1(j, this.K)) != null && D1.intValue() == 5) {
                zt4 zt4Var = this.F;
                if (zt4Var != null) {
                    hl.r(zt4Var);
                }
                this.F = null;
                return;
            }
            return;
        }
        if (this.a != null) {
            long longValue = ((Long) objArr[0]).longValue();
            TLRPC.TL_sendMessageEmojiInteraction tL_sendMessageEmojiInteraction = (TLRPC.TL_sendMessageEmojiInteraction) objArr[1];
            if (longValue == j && M.contains(tL_sendMessageEmojiInteraction.emoticon)) {
                int i4 = tL_sendMessageEmojiInteraction.msg_id;
                if (tL_sendMessageEmojiInteraction.interaction.data != null) {
                    try {
                        JSONArray jSONArray = new JSONObject(tL_sendMessageEmojiInteraction.interaction.data).getJSONArray("a");
                        for (int i5 = 0; i5 < jSONArray.length(); i5++) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i5);
                            hl.e3(new cw3(this, i4, jSONObject.optInt("i", 1) - 1), (long) (jSONObject.optDouble("t", 0.0d) * 1000.0d));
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
        float f3;
        ImageReceiver imageReceiver;
        a77 a77Var;
        if (this.G.isEmpty()) {
            return;
        }
        int i = 0;
        while (true) {
            int size = this.G.size();
            arrayList = this.G;
            if (i >= size) {
                break;
            }
            ew3 ew3Var = (ew3) arrayList.get(i);
            if (this.a != null) {
                ew3Var.c = false;
                int i2 = 0;
                while (true) {
                    if (i2 >= this.I.getChildCount()) {
                        f = 3.0f;
                        f2 = 2.0f;
                        f3 = 0.0f;
                        break;
                    }
                    View childAt = this.I.getChildAt(i2);
                    if (childAt instanceof fc2) {
                        fc2 fc2Var = (fc2) childAt;
                        a77Var = fc2Var.getMessageObject();
                        imageReceiver = fc2Var.getPhotoImage();
                    } else if (childAt instanceof fl1) {
                        fl1 fl1Var = (fl1) childAt;
                        a77Var = fl1Var.getMessageObject();
                        imageReceiver = fl1Var.getPhotoImage();
                    } else {
                        imageReceiver = null;
                        a77Var = null;
                    }
                    if (a77Var == null || a77Var.e1() != ew3Var.p) {
                        i2++;
                    } else {
                        ew3Var.c = true;
                        float x = childAt.getX() + this.I.getX();
                        float y = childAt.getY() + this.I.getY();
                        f3 = childAt.getY();
                        f = 3.0f;
                        float f4 = imageReceiver.N0;
                        ew3Var.d = f4;
                        f2 = 2.0f;
                        ew3Var.e = imageReceiver.O0;
                        if (ew3Var.i && (childAt instanceof fc2)) {
                            fc2 fc2Var2 = (fc2) childAt;
                            float f5 = (f() * hl.p) / 1.3f;
                            float f6 = f5 / 3.0f;
                            ew3Var.d = f6;
                            ew3Var.e = f6;
                            float f7 = f5 / 2.0f;
                            ew3Var.a = Utilities.i((fc2Var2.getTimeX() + x) - f7, hl.q.x - f5, 0.0f);
                            ew3Var.b = (fc2Var2.getTimeY() + y) - f7;
                        } else {
                            boolean z = ew3Var.h;
                            float f8 = x + imageReceiver.L0;
                            if (z) {
                                ew3Var.a = f8;
                                ew3Var.b = y + imageReceiver.M0;
                            } else {
                                float f9 = y + imageReceiver.M0;
                                float M2 = ew3Var.m ? ((-f4) * 2.0f) + hl.M(24.0f) + f8 : (-hl.M(24.0f)) + f8;
                                float f10 = f9 - imageReceiver.N0;
                                ew3Var.a = M2;
                                ew3Var.b = f10;
                            }
                        }
                    }
                }
                if (!ew3Var.c || ew3Var.e + f3 < this.a.R9 || f3 > this.I.getMeasuredHeight() - this.a.ab) {
                    ew3Var.n = true;
                }
                if (ew3Var.h) {
                    float f11 = ew3Var.e / f2;
                    boolean z2 = ((float) this.I.getMeasuredHeight()) - f3 <= f11;
                    boolean z3 = (f3 - this.a.R9) + f11 <= 0.0f;
                    if (z2 || z3) {
                        ew3Var.n = true;
                    }
                }
                if (ew3Var.n) {
                    float f12 = ew3Var.o;
                    if (f12 != 1.0f) {
                        float i3 = Utilities.i(f12 + 0.10666667f, 1.0f, 0.0f);
                        ew3Var.o = i3;
                        ew3Var.r.setAlpha(1.0f - i3);
                        this.a.m1.invalidate();
                    }
                }
            } else {
                f = 3.0f;
                f2 = 2.0f;
                g(ew3Var);
            }
            boolean z4 = !ew3Var.l && ew3Var.n;
            if (!z4) {
                if (!ew3Var.h || ew3Var.i) {
                    yl ylVar = ew3Var.j;
                    if (ylVar != null) {
                        float f13 = ew3Var.a + ew3Var.f;
                        float f14 = ew3Var.b + ew3Var.g;
                        float f15 = ew3Var.d * f;
                        ylVar.e((int) f13, (int) f14, (int) (f13 + f15), (int) (f14 + f15));
                        ew3Var.j.b(canvas);
                    } else {
                        ImageReceiver imageReceiver2 = ew3Var.r;
                        float f16 = ew3Var.a + ew3Var.f;
                        float f17 = ew3Var.b + ew3Var.g;
                        float f18 = ew3Var.d * f;
                        imageReceiver2.i0(f16, f17, f18, f18);
                        if (ew3Var.m) {
                            ew3Var.r.h(canvas, null);
                        } else {
                            canvas.save();
                            canvas.scale(-1.0f, 1.0f, ew3Var.r.r(), ew3Var.r.s());
                            ew3Var.r.h(canvas, null);
                            canvas.restore();
                        }
                    }
                } else {
                    float f19 = ew3Var.e;
                    float f20 = 1.49926f * f19;
                    float f21 = 0.0546875f * f20;
                    float f22 = (((f19 / f2) + ew3Var.b) - (f20 / f2)) - (0.00279f * f20);
                    boolean z5 = ew3Var.m;
                    ImageReceiver imageReceiver3 = ew3Var.r;
                    float f23 = ew3Var.a;
                    if (z5) {
                        imageReceiver3.i0(((f23 + ew3Var.d) - f20) + f21, f22, f20, f20);
                    } else {
                        imageReceiver3.i0(f23 - f21, f22, f20, f20);
                    }
                    if (ew3Var.m) {
                        ew3Var.r.h(canvas, null);
                    } else {
                        canvas.save();
                        canvas.scale(-1.0f, 1.0f, ew3Var.r.r(), ew3Var.r.s());
                        ew3Var.r.h(canvas, null);
                        canvas.restore();
                    }
                }
            }
            yl ylVar2 = ew3Var.j;
            boolean c = ylVar2 != null ? ylVar2.c() : ew3Var.l && ew3Var.r.y() != null && ew3Var.r.y().b0 >= ew3Var.r.y().e[0] + (-2);
            if (ew3Var.o == 1.0f || c || z4) {
                ew3 ew3Var2 = (ew3) this.G.remove(i);
                if (ew3Var.h && ew3Var.r.y() != null) {
                    ew3Var2.r.y().I(0, true, true);
                }
                ew3Var2.r.K();
                yl ylVar3 = ew3Var2.j;
                if (ylVar3 != null) {
                    ylVar3.d(this.H);
                }
                i--;
            } else if (ew3Var.r.y() != null && ew3Var.r.y().l0) {
                ew3Var.l = true;
            } else if (ew3Var.r.y() != null && !ew3Var.r.y().l0) {
                ew3Var.r.y().I(0, true, false);
                ew3Var.r.y().start();
            }
            i++;
        }
        if (arrayList.isEmpty()) {
            h();
        }
        this.H.invalidate();
    }

    public final void i() {
        this.n = true;
        b();
        lq7.f(this.b).b(this, lq7.y0);
        lq7.f(this.b).b(this, lq7.W4);
        lq7.f(this.b).b(this, 2);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.G;
            if (i >= arrayList.size()) {
                return;
            }
            ((ew3) arrayList.get(i)).r.I();
            if (((ew3) arrayList.get(i)).j != null) {
                ((ew3) arrayList.get(i)).j.f(this.H);
            }
            i++;
        }
    }

    public final void j() {
        int i = 0;
        this.n = false;
        lq7.f(this.b).n(this, lq7.y0);
        lq7.f(this.b).n(this, lq7.W4);
        lq7.f(this.b).n(this, 2);
        while (true) {
            ArrayList arrayList = this.G;
            if (i >= arrayList.size()) {
                arrayList.clear();
                return;
            }
            ((ew3) arrayList.get(i)).r.K();
            if (((ew3) arrayList.get(i)).j != null) {
                ((ew3) arrayList.get(i)).j.d(this.H);
            }
            i++;
        }
    }

    public final void k(fc2 fc2Var, cv1 cv1Var, boolean z) {
        if (cv1Var.x() || fc2Var.getMessageObject() == null || fc2Var.getMessageObject().e1() < 0) {
            return;
        }
        if (fc2Var.getMessageObject().V3() || cv1Var.f != null) {
            boolean z2 = false;
            boolean n = n(fc2Var, -1, z, false);
            if (z && n) {
                String V1 = fc2Var.getMessageObject().V1();
                if (!vx3.a(V1) && !"🍑".equals(V1) && !"⚰".equals(V1) && !fc2Var.getMessageObject().V3() && !fc2Var.getMessageObject().F2()) {
                    try {
                        fc2Var.performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                }
            }
            if (fc2Var.getMessageObject().V3() || fc2Var.getEffect() != null || (!z && fc2Var.getMessageObject().o != null)) {
                fc2Var.getMessageObject().R = false;
                fc2Var.getMessageObject().k.premiumEffectWasPlayed = true;
                cv1Var.getMessagesStorage().Z1(this.J, fc2Var.getMessageObject().k);
                return;
            }
            Integer D1 = ef7.s1(this.b).D1(this.J, this.K);
            if ((D1 == null || D1.intValue() != 5) && this.F == null && n) {
                w21 w21Var = w21.x;
                if ((w21Var == null || !w21Var.m) && qia.Z0 > 0 && wec.h(this.b).e() != cv1Var.f.id) {
                    qia.Z0--;
                    a.b.getSharedPreferences("mainconfig", 0).edit().putInt("emojiInteractionsHintCount", qia.Z0).apply();
                    h7b h7bVar = new h7b(cv1Var.getParentActivity(), null, 1, -1, fc2Var.getMessageObject().F2() ? fc2Var.getMessageObject().F0() : qu6.d0(this.b).V(fc2Var.getMessageObject().V1()), cv1Var.getResourceProvider());
                    h7bVar.c.setVisibility(8);
                    h7bVar.b.setText(bw3.m(hl.T2(xd6.a0("EmojiInteractionTapHint", null, 2131751134, cv1Var.f.first_name)), h7bVar.b.getPaint().getFontMetricsInt(), false, null, 0));
                    h7bVar.b.setTypeface(null);
                    h7bVar.b.setMaxLines(3);
                    h7bVar.b.setSingleLine(false);
                    zt4 zt4Var = new zt4(this, w21.g(cv1Var, h7bVar, 2750), z2, (byte) 7);
                    this.F = zt4Var;
                    hl.e3(zt4Var, 1500L);
                }
            }
        }
    }

    public final void l(fc2 fc2Var) {
        ArrayList arrayList;
        a77 messageObject = fc2Var.getMessageObject();
        if (messageObject.V3()) {
            return;
        }
        String V1 = messageObject.V1();
        if (V1 == null) {
            V1 = messageObject.k.message;
        }
        String p = p(V1);
        if (!M.contains(p) || (arrayList = (ArrayList) this.e.get(p)) == null || arrayList.isEmpty()) {
            return;
        }
        int min = Math.min(1, arrayList.size());
        for (int i = 0; i < min; i++) {
            m((TLRPC.Document) arrayList.get(i));
        }
    }

    public final void m(TLRPC.Document document) {
        if (document != null) {
            HashMap hashMap = this.L;
            if (hashMap == null || !hashMap.containsKey(Long.valueOf(document.id))) {
                HashMap hashMap2 = this.L;
                if (hashMap2 == null) {
                    hashMap2 = new HashMap();
                    this.L = hashMap2;
                }
                hashMap2.put(Long.valueOf(document.id), Boolean.TRUE);
                qu6.d0(this.b).n1(mp5.b(document), 2);
            }
        }
    }

    public final boolean n(fc2 fc2Var, int i, boolean z, boolean z2) {
        if (fc2Var == null || this.G.size() > 12) {
            return false;
        }
        a77 messageObject = fc2Var.getMessageObject();
        if (fc2Var.getEffect() == null && !fc2Var.getPhotoImage().E()) {
            return false;
        }
        String V1 = messageObject.V1();
        if (V1 == null) {
            V1 = messageObject.k.message;
        }
        if (fc2Var.getEffect() == null && V1 == null) {
            return false;
        }
        float f = fc2Var.getPhotoImage().O0;
        float f2 = fc2Var.getPhotoImage().N0;
        if (fc2Var.getEffect() != null || (f > 0.0f && f2 > 0.0f)) {
            return d(p(V1), fc2Var.getMessageObject().e1(), fc2Var.getMessageObject().F0(), messageObject, i, z, z2, f2, f, fc2Var.getMessageObject().O3());
        }
        return false;
    }

    public final void o(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, a77 a77Var) {
        cv1 cv1Var = this.a;
        if (cv1Var == null || ef7.s1(this.b).M3() || cv1Var.getParentActivity() == null) {
            return;
        }
        h7b h7bVar = new h7b(this.H.getContext(), null, 1, -1, a77Var.F0(), cv1Var.getResourceProvider());
        h7bVar.b.setText(tL_messages_stickerSet.set.title);
        h7bVar.c.setText(xd6.M0(2131746669, null));
        u21 u21Var = new u21(cv1Var.getResourceProvider(), cv1Var.getParentActivity(), true);
        h7bVar.setButton(u21Var);
        u21Var.b = new ie3(this, a77Var, (byte) 28);
        u21Var.e(xd6.M0(2131743207, null));
        w21 g = w21.g(cv1Var, h7bVar, 2750);
        g.b = a77Var.e1();
        g.j();
    }

    public void g(ew3 ew3Var) {
    }

    public void h() {
    }

    public fw3(int i, FrameLayout frameLayout) {
        this.H = frameLayout;
        this.b = i;
    }
}
