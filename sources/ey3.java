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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class ey3 implements nu7 {
    public static final HashSet M = new HashSet();
    public static final HashSet N;
    public kf3 E;
    public gw4 F;
    public final FrameLayout H;
    public final fs1 I;
    public final long J;
    public final long K;
    public HashMap L;
    public final hw1 a;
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

    public ey3(hw1 hw1Var, FrameLayout frameLayout, fs1 fs1Var, int i, long j, long j2) {
        this.a = hw1Var;
        this.H = frameLayout;
        this.I = fs1Var;
        this.b = i;
        this.J = j;
        this.K = j2;
    }

    public static boolean a(td2 td2Var, float f, int i) {
        float s = td2Var.getPhotoImage().s() + td2Var.getY();
        return s > f && s < ((float) i);
    }

    public static int f() {
        float min;
        float f;
        if (am.R1()) {
            min = am.R0();
            f = 0.4f;
        } else {
            Point point = am.q;
            min = Math.min(point.x, point.y);
            f = 0.5f;
        }
        return (int) ((((int) (min * f)) * 2.0f) / am.p);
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
        TLRPC.TL_messages_stickerSet q0 = rx6.d0(this.b).q0("EmojiAnimations");
        this.c = q0;
        if (q0 == null) {
            q0 = rx6.d0(this.b).o0("EmojiAnimations");
            this.c = q0;
        }
        if (q0 == null) {
            rx6.d0(this.b).e1("EmojiAnimations", false, true);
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
            ((dy3) arrayList.get(i)).r.K();
            if (((dy3) arrayList.get(i)).j != null) {
                ((dy3) arrayList.get(i)).j.d(this.H);
            }
            i++;
        }
    }

    public final boolean d(String str, int i, TLRPC.Document document, ca7 ca7Var, int i2, boolean z, boolean z2, float f, float f2, boolean z3) {
        Random random;
        TLRPC.Document document2;
        boolean z4;
        TLRPC.VideoSize videoSize;
        int abs;
        Random random2;
        boolean z5;
        kf3 kf3Var;
        boolean z6;
        int i3 = i2;
        boolean z7 = ca7Var != null && ca7Var.W3();
        boolean z8 = (ca7Var == null || ca7Var.N0() == null) ? false : true;
        if (z8 || z7 || M.contains(str)) {
            ArrayList arrayList = (ArrayList) this.e.get(str);
            if (z8 || ((arrayList != null && !arrayList.isEmpty()) || z7)) {
                int i4 = 0;
                int i5 = 0;
                int i6 = 0;
                while (true) {
                    ArrayList arrayList2 = this.G;
                    if (i4 >= arrayList2.size()) {
                        byte b = 29;
                        if (z && z7 && i5 > 0) {
                            e41 e41Var = e41.x;
                            if (e41Var != null && e41Var.b == ca7Var.f1()) {
                                return false;
                            }
                            TLRPC.InputStickerSet k1 = ca7.k1(ca7Var.k);
                            TLRPC.TL_messages_stickerSet q0 = k1.short_name != null ? rx6.d0(this.b).q0(k1.short_name) : null;
                            if (q0 == null) {
                                q0 = rx6.d0(this.b).p0(k1.id);
                            }
                            if (q0 != null) {
                                o(q0, ca7Var);
                                return false;
                            }
                            TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
                            tL_messages_getStickerSet.stickerset = k1;
                            ConnectionsManager.getInstance(this.b).sendRequest(tL_messages_getStickerSet, new jm(this, ca7Var, b));
                            return false;
                        }
                        if (i5 >= 4) {
                            return false;
                        }
                        Random random3 = this.h;
                        if (z8) {
                            TLRPC.TL_availableEffect N0 = ca7Var.N0();
                            TLRPC.messages_AvailableEffects E0 = li7.s1(this.b).E0();
                            if (E0 == null) {
                                return false;
                            }
                            boolean z9 = z7;
                            long j = N0.effect_animation_id;
                            if (j == 0) {
                                j = N0.effect_sticker_id;
                            }
                            int i7 = 0;
                            while (true) {
                                if (i7 >= E0.documents.size()) {
                                    document2 = null;
                                    break;
                                }
                                document2 = E0.documents.get(i7);
                                long j2 = j;
                                if (document2 != null && document2.id == j2) {
                                    break;
                                }
                                i7++;
                                j = j2;
                            }
                            if (document2 == null) {
                                return false;
                            }
                            if (N0.effect_sticker_id != 0) {
                                videoSize = ca7.G1(document2);
                                z6 = videoSize != null;
                            } else {
                                z6 = z9;
                                videoSize = null;
                            }
                            z4 = z6;
                            random = random3;
                        } else {
                            boolean z10 = z7;
                            if (z10) {
                                document2 = ca7Var.F0();
                                videoSize = ca7.G1(ca7Var.F0());
                                random = random3;
                                z4 = z10;
                            } else {
                                if (ca7Var == null || !ca7Var.G2()) {
                                    random = random3;
                                    if (i3 < 0 || i3 > arrayList.size() - 1) {
                                        i3 = Math.abs(random.nextInt()) % arrayList.size();
                                    }
                                    document2 = (TLRPC.Document) arrayList.get(i3);
                                } else {
                                    if (i3 < 0 || i3 > arrayList.size() - 1) {
                                        ArrayList arrayList3 = new ArrayList();
                                        int i8 = 0;
                                        while (i8 < arrayList.size()) {
                                            TLRPC.Document document3 = (TLRPC.Document) arrayList.get(i8);
                                            if (document3 == null) {
                                                random2 = random3;
                                            } else {
                                                HashMap hashMap = this.L;
                                                random2 = random3;
                                                Boolean bool = hashMap != null ? (Boolean) hashMap.get(Long.valueOf(document3.id)) : null;
                                                if (bool != null && bool.booleanValue()) {
                                                    arrayList3.add(Integer.valueOf(i8));
                                                }
                                            }
                                            i8++;
                                            random3 = random2;
                                        }
                                        random = random3;
                                        abs = arrayList3.isEmpty() ? Math.abs(random.nextInt()) % arrayList.size() : ((Integer) arrayList3.get(Math.abs(random.nextInt()) % arrayList3.size())).intValue();
                                    } else {
                                        abs = i3;
                                        random = random3;
                                    }
                                    document2 = (TLRPC.Document) arrayList.get(abs);
                                    i3 = abs;
                                }
                                z4 = z10;
                                videoSize = null;
                            }
                        }
                        if (document2 == null && videoSize == null) {
                            return false;
                        }
                        dy3 dy3Var = new dy3();
                        dy3Var.h = z4;
                        dy3Var.i = z8;
                        if (!z8) {
                            dy3Var.f = ((random.nextInt() % 101) / 100.0f) * (f / 4.0f);
                            dy3Var.g = ((random.nextInt() % 101) / 100.0f) * (f2 / 4.0f);
                        }
                        dy3Var.p = i;
                        dy3Var.q = document2;
                        dy3Var.m = z3;
                        ImageReceiver imageReceiver = dy3Var.r;
                        imageReceiver.u0 = true;
                        imageReceiver.t0 = z;
                        if (uma.o() > 1) {
                            boolean z11 = o21.a;
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                        int i9 = i3;
                        HashMap hashMap2 = this.f;
                        boolean z12 = z4;
                        if (videoSize == null) {
                            int f3 = f();
                            Integer num = (Integer) hashMap2.get(Long.valueOf(document2.id));
                            int intValue = (num == null ? 0 : num.intValue()) + 1;
                            hashMap2.put(Long.valueOf(document2.id), Integer.valueOf(intValue));
                            vs5 b2 = vs5.b(document2);
                            StringBuilder sb = new StringBuilder();
                            sb.append(intValue);
                            sb.append("_");
                            imageReceiver.w1 = gp9.l(sb, dy3Var.p, "_");
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(f3);
                            sb2.append("_");
                            sb2.append(f3);
                            sb2.append(z5 ? "_pcache" : "");
                            dy3Var.r.d0(b2, sb2.toString(), null, "tgs", this.c, 1);
                            imageReceiver.h1 = new cy3(this, dy3Var, z, ca7Var);
                            if (imageReceiver.y() != null) {
                                imageReceiver.y().J(0, false, true);
                            }
                        } else {
                            int f4 = f();
                            if (i6 > 0) {
                                Integer num2 = (Integer) hashMap2.get(Long.valueOf(document2.id));
                                int intValue2 = num2 == null ? 0 : num2.intValue();
                                hashMap2.put(Long.valueOf(document2.id), Integer.valueOf((intValue2 + 1) % 4));
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append(intValue2);
                                sb3.append("_");
                                imageReceiver.w1 = gp9.l(sb3, dy3Var.p, "_");
                            }
                            dy3Var.q = document2;
                            vs5 d = vs5.d(videoSize, document2);
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append(f4);
                            sb4.append("_");
                            sb4.append(f4);
                            sb4.append(z5 ? "_pcache" : "");
                            dy3Var.r.d0(d, sb4.toString(), null, "tgs", this.c, 1);
                        }
                        imageReceiver.m0(ConnectionsManager.DEFAULT_DATACENTER_ID);
                        imageReceiver.M(0);
                        if (imageReceiver.y() != null) {
                            if (dy3Var.h) {
                                imageReceiver.y().J(0, false, true);
                            }
                            imageReceiver.y().start();
                        }
                        arrayList2.add(dy3Var);
                        imageReceiver.I();
                        FrameLayout frameLayout = this.H;
                        imageReceiver.p0(frameLayout);
                        frameLayout.invalidate();
                        if (z && !z12 && djc.h(this.b).n != this.J) {
                            int i10 = this.r;
                            if (i10 != 0 && i10 != i && (kf3Var = this.E) != null) {
                                am.r(kf3Var);
                                this.E.run();
                            }
                            this.r = i;
                            this.w = str;
                            long j3 = this.s;
                            ArrayList arrayList4 = this.y;
                            ArrayList arrayList5 = this.x;
                            if (j3 == 0) {
                                this.s = System.currentTimeMillis();
                                arrayList5.clear();
                                arrayList4.clear();
                                arrayList5.add(0L);
                                arrayList4.add(Integer.valueOf(i9));
                            } else {
                                arrayList5.add(Long.valueOf(System.currentTimeMillis() - this.s));
                                arrayList4.add(Integer.valueOf(i9));
                            }
                            kf3 kf3Var2 = this.E;
                            if (kf3Var2 != null) {
                                am.r(kf3Var2);
                                this.E = null;
                            }
                            kf3 kf3Var3 = new kf3(this, (byte) 29);
                            this.E = kf3Var3;
                            am.g3(kf3Var3, 500L);
                        }
                        if (!z2) {
                            return true;
                        }
                        li7.s1(this.b).Q4(11, 0, this.J, this.K, str);
                        return true;
                    }
                    if (((dy3) arrayList2.get(i4)).p == i) {
                        i5++;
                        if (!z8 && (((dy3) arrayList2.get(i4)).r.y() == null || ((dy3) arrayList2.get(i4)).r.y().u())) {
                            return false;
                        }
                    }
                    if (((dy3) arrayList2.get(i4)).q != null && document != null && ((dy3) arrayList2.get(i4)).q.id == document.id) {
                        i6++;
                    }
                    i4++;
                }
            }
        }
        return false;
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Integer D1;
        if (i == ru7.A0) {
            if ("EmojiAnimations".equals((String) objArr[0])) {
                b();
                return;
            }
            return;
        }
        int i3 = ru7.Y4;
        long j = this.J;
        if (i != i3) {
            if (i == 2 && (D1 = li7.s1(this.b).D1(j, this.K)) != null && D1.intValue() == 5) {
                gw4 gw4Var = this.F;
                if (gw4Var != null) {
                    am.r(gw4Var);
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
                            am.g3(new by3(this, i4, jSONObject.optInt("i", 1) - 1), (long) (jSONObject.optDouble("t", 0.0d) * 1000.0d));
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
        ca7 ca7Var;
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
            dy3 dy3Var = (dy3) arrayList.get(i);
            if (this.a != null) {
                dy3Var.c = false;
                int i2 = 0;
                while (true) {
                    if (i2 >= this.I.getChildCount()) {
                        f = 3.0f;
                        f2 = 2.0f;
                        f3 = 0.0f;
                        break;
                    }
                    View childAt = this.I.getChildAt(i2);
                    if (childAt instanceof td2) {
                        td2 td2Var = (td2) childAt;
                        ca7Var = td2Var.getMessageObject();
                        imageReceiver = td2Var.getPhotoImage();
                    } else if (childAt instanceof mm1) {
                        mm1 mm1Var = (mm1) childAt;
                        ca7Var = mm1Var.getMessageObject();
                        imageReceiver = mm1Var.getPhotoImage();
                    } else {
                        imageReceiver = null;
                        ca7Var = null;
                    }
                    if (ca7Var == null || ca7Var.f1() != dy3Var.p) {
                        i2++;
                    } else {
                        dy3Var.c = true;
                        float x = childAt.getX() + this.I.getX();
                        float y = childAt.getY() + this.I.getY();
                        f3 = childAt.getY();
                        f = 3.0f;
                        float f4 = imageReceiver.N0;
                        dy3Var.d = f4;
                        f2 = 2.0f;
                        dy3Var.e = imageReceiver.O0;
                        if (dy3Var.i && (childAt instanceof td2)) {
                            td2 td2Var2 = (td2) childAt;
                            float f5 = (f() * am.p) / 1.3f;
                            float f6 = f5 / 3.0f;
                            dy3Var.d = f6;
                            dy3Var.e = f6;
                            float f7 = f5 / 2.0f;
                            dy3Var.a = Utilities.i((td2Var2.getTimeX() + x) - f7, am.q.x - f5, 0.0f);
                            dy3Var.b = (td2Var2.getTimeY() + y) - f7;
                        } else {
                            boolean z = dy3Var.h;
                            float f8 = x + imageReceiver.L0;
                            if (z) {
                                dy3Var.a = f8;
                                dy3Var.b = y + imageReceiver.M0;
                            } else {
                                float f9 = y + imageReceiver.M0;
                                float M2 = dy3Var.m ? ((-f4) * 2.0f) + am.M(24.0f) + f8 : (-am.M(24.0f)) + f8;
                                float f10 = f9 - imageReceiver.N0;
                                dy3Var.a = M2;
                                dy3Var.b = f10;
                            }
                        }
                    }
                }
                if (!dy3Var.c || dy3Var.e + f3 < this.a.R9 || f3 > this.I.getMeasuredHeight() - this.a.eb) {
                    dy3Var.n = true;
                }
                if (dy3Var.h) {
                    float f11 = dy3Var.e / f2;
                    boolean z2 = ((float) this.I.getMeasuredHeight()) - f3 <= f11;
                    boolean z3 = (f3 - this.a.R9) + f11 <= 0.0f;
                    if (z2 || z3) {
                        dy3Var.n = true;
                    }
                }
                if (dy3Var.n) {
                    float f12 = dy3Var.o;
                    if (f12 != 1.0f) {
                        float i3 = Utilities.i(f12 + 0.10666667f, 1.0f, 0.0f);
                        dy3Var.o = i3;
                        dy3Var.r.setAlpha(1.0f - i3);
                        this.a.m1.invalidate();
                    }
                }
            } else {
                f = 3.0f;
                f2 = 2.0f;
                g(dy3Var);
            }
            boolean z4 = !dy3Var.l && dy3Var.n;
            if (!z4) {
                if (!dy3Var.h || dy3Var.i) {
                    rm rmVar = dy3Var.j;
                    if (rmVar != null) {
                        float f13 = dy3Var.a + dy3Var.f;
                        float f14 = dy3Var.b + dy3Var.g;
                        float f15 = dy3Var.d * f;
                        rmVar.e((int) f13, (int) f14, (int) (f13 + f15), (int) (f14 + f15));
                        dy3Var.j.b(canvas);
                    } else {
                        ImageReceiver imageReceiver2 = dy3Var.r;
                        float f16 = dy3Var.a + dy3Var.f;
                        float f17 = dy3Var.b + dy3Var.g;
                        float f18 = dy3Var.d * f;
                        imageReceiver2.i0(f16, f17, f18, f18);
                        if (dy3Var.m) {
                            dy3Var.r.h(canvas, null);
                        } else {
                            canvas.save();
                            canvas.scale(-1.0f, 1.0f, dy3Var.r.r(), dy3Var.r.s());
                            dy3Var.r.h(canvas, null);
                            canvas.restore();
                        }
                    }
                } else {
                    float f19 = dy3Var.e;
                    float f20 = 1.49926f * f19;
                    float f21 = 0.0546875f * f20;
                    float f22 = (((f19 / f2) + dy3Var.b) - (f20 / f2)) - (0.00279f * f20);
                    boolean z5 = dy3Var.m;
                    ImageReceiver imageReceiver3 = dy3Var.r;
                    float f23 = dy3Var.a;
                    if (z5) {
                        imageReceiver3.i0(((f23 + dy3Var.d) - f20) + f21, f22, f20, f20);
                    } else {
                        imageReceiver3.i0(f23 - f21, f22, f20, f20);
                    }
                    if (dy3Var.m) {
                        dy3Var.r.h(canvas, null);
                    } else {
                        canvas.save();
                        canvas.scale(-1.0f, 1.0f, dy3Var.r.r(), dy3Var.r.s());
                        dy3Var.r.h(canvas, null);
                        canvas.restore();
                    }
                }
            }
            rm rmVar2 = dy3Var.j;
            boolean c = rmVar2 != null ? rmVar2.c() : dy3Var.l && dy3Var.r.y() != null && dy3Var.r.y().b0 >= dy3Var.r.y().e[0] + (-2);
            if (dy3Var.o == 1.0f || c || z4) {
                dy3 dy3Var2 = (dy3) this.G.remove(i);
                if (dy3Var.h && dy3Var.r.y() != null) {
                    dy3Var2.r.y().J(0, true, true);
                }
                dy3Var2.r.K();
                rm rmVar3 = dy3Var2.j;
                if (rmVar3 != null) {
                    rmVar3.d(this.H);
                }
                i--;
            } else if (dy3Var.r.y() != null && dy3Var.r.y().l0) {
                dy3Var.l = true;
            } else if (dy3Var.r.y() != null && !dy3Var.r.y().l0) {
                dy3Var.r.y().J(0, true, false);
                dy3Var.r.y().start();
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
        ru7.f(this.b).b(this, ru7.A0);
        ru7.f(this.b).b(this, ru7.Y4);
        ru7.f(this.b).b(this, 2);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.G;
            if (i >= arrayList.size()) {
                return;
            }
            ((dy3) arrayList.get(i)).r.I();
            if (((dy3) arrayList.get(i)).j != null) {
                ((dy3) arrayList.get(i)).j.f(this.H);
            }
            i++;
        }
    }

    public final void j() {
        int i = 0;
        this.n = false;
        ru7.f(this.b).n(this, ru7.A0);
        ru7.f(this.b).n(this, ru7.Y4);
        ru7.f(this.b).n(this, 2);
        while (true) {
            ArrayList arrayList = this.G;
            if (i >= arrayList.size()) {
                arrayList.clear();
                return;
            }
            ((dy3) arrayList.get(i)).r.K();
            if (((dy3) arrayList.get(i)).j != null) {
                ((dy3) arrayList.get(i)).j.d(this.H);
            }
            i++;
        }
    }

    public final void k(td2 td2Var, hw1 hw1Var, boolean z) {
        if (hw1Var.z() || td2Var.getMessageObject() == null || td2Var.getMessageObject().f1() < 0) {
            return;
        }
        if (td2Var.getMessageObject().W3() || hw1Var.f != null) {
            boolean z2 = false;
            boolean n = n(td2Var, -1, z, false);
            if (z && n) {
                String W1 = td2Var.getMessageObject().W1();
                if (!uz3.a(W1) && !"🍑".equals(W1) && !"⚰".equals(W1) && !td2Var.getMessageObject().W3() && !td2Var.getMessageObject().G2()) {
                    try {
                        td2Var.performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                }
            }
            if (td2Var.getMessageObject().W3() || td2Var.getEffect() != null || (!z && td2Var.getMessageObject().o != null)) {
                td2Var.getMessageObject().R = false;
                td2Var.getMessageObject().k.premiumEffectWasPlayed = true;
                hw1Var.getMessagesStorage().a2(this.J, td2Var.getMessageObject().k);
                return;
            }
            Integer D1 = li7.s1(this.b).D1(this.J, this.K);
            if ((D1 == null || D1.intValue() != 5) && this.F == null && n) {
                e41 e41Var = e41.x;
                if ((e41Var == null || !e41Var.m) && uma.Y0 > 0 && djc.h(this.b).e() != hw1Var.f.id) {
                    uma.Y0--;
                    a.b.getSharedPreferences("mainconfig", 0).edit().putInt("emojiInteractionsHintCount", uma.Y0).apply();
                    tbb tbbVar = new tbb(hw1Var.getParentActivity(), null, 1, -1, td2Var.getMessageObject().G2() ? td2Var.getMessageObject().F0() : rx6.d0(this.b).V(td2Var.getMessageObject().W1()), hw1Var.getResourceProvider());
                    tbbVar.c.setVisibility(8);
                    tbbVar.b.setText(ay3.m(am.V2(jh6.a0("EmojiInteractionTapHint", null, 2131751136, hw1Var.f.first_name)), tbbVar.b.getPaint().getFontMetricsInt(), false, null, 0));
                    tbbVar.b.setTypeface(null);
                    tbbVar.b.setMaxLines(3);
                    tbbVar.b.setSingleLine(false);
                    gw4 gw4Var = new gw4(this, e41.g(hw1Var, tbbVar, 2750), z2, (byte) 7);
                    this.F = gw4Var;
                    am.g3(gw4Var, 1500L);
                }
            }
        }
    }

    public final void l(td2 td2Var) {
        ArrayList arrayList;
        ca7 messageObject = td2Var.getMessageObject();
        if (messageObject.W3()) {
            return;
        }
        String W1 = messageObject.W1();
        if (W1 == null) {
            W1 = messageObject.k.message;
        }
        String p = p(W1);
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
                rx6.d0(this.b).n1(vs5.b(document), 2);
            }
        }
    }

    public final boolean n(td2 td2Var, int i, boolean z, boolean z2) {
        if (td2Var == null || this.G.size() > 12) {
            return false;
        }
        ca7 messageObject = td2Var.getMessageObject();
        if (td2Var.getEffect() == null && !td2Var.getPhotoImage().E()) {
            return false;
        }
        String W1 = messageObject.W1();
        if (W1 == null) {
            W1 = messageObject.k.message;
        }
        if (td2Var.getEffect() == null && W1 == null) {
            return false;
        }
        float f = td2Var.getPhotoImage().O0;
        float f2 = td2Var.getPhotoImage().N0;
        if (td2Var.getEffect() != null || (f > 0.0f && f2 > 0.0f)) {
            return d(p(W1), td2Var.getMessageObject().f1(), td2Var.getMessageObject().F0(), messageObject, i, z, z2, f2, f, td2Var.getMessageObject().P3());
        }
        return false;
    }

    public final void o(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, ca7 ca7Var) {
        hw1 hw1Var = this.a;
        if (hw1Var == null || li7.s1(this.b).N3() || hw1Var.getParentActivity() == null) {
            return;
        }
        tbb tbbVar = new tbb(this.H.getContext(), null, 1, -1, ca7Var.F0(), hw1Var.getResourceProvider());
        tbbVar.b.setText(tL_messages_stickerSet.set.title);
        tbbVar.c.setText(jh6.M0(2131746608, null));
        c41 c41Var = new c41(hw1Var.getResourceProvider(), hw1Var.getParentActivity(), true);
        tbbVar.setButton(c41Var);
        c41Var.b = new fg3(this, ca7Var, (byte) 28);
        c41Var.e(jh6.M0(2131743134, null));
        e41 g = e41.g(hw1Var, tbbVar, 2750);
        g.b = ca7Var.f1();
        g.j();
    }

    public void g(dy3 dy3Var) {
    }

    public void h() {
    }

    public ey3(int i, FrameLayout frameLayout) {
        this.H = frameLayout;
        this.b = i;
    }
}
