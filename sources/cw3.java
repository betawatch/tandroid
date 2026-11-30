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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class cw3 implements ap7 {
    public static final HashSet M = new HashSet();
    public static final HashSet N;
    public ih3 E;
    public ut4 F;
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

    public cw3(cv1 cv1Var, FrameLayout frameLayout, yq1 yq1Var, int i, long j, long j2) {
        this.a = cv1Var;
        this.H = frameLayout;
        this.I = yq1Var;
        this.b = i;
        this.J = j;
        this.K = j2;
    }

    public static boolean a(ec2 ec2Var, float f, int i) {
        float s = ec2Var.getPhotoImage().s() + ec2Var.getY();
        return s > f && s < ((float) i);
    }

    public static int f() {
        float min;
        float f;
        if (gl.P1()) {
            min = gl.Q0();
            f = 0.4f;
        } else {
            Point point = gl.q;
            min = Math.min(point.x, point.y);
            f = 0.5f;
        }
        return (int) ((((int) (min * f)) * 2.0f) / gl.p);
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
        TLRPC.TL_messages_stickerSet q0 = ot6.d0(this.b).q0("EmojiAnimations");
        this.c = q0;
        if (q0 == null) {
            q0 = ot6.d0(this.b).o0("EmojiAnimations");
            this.c = q0;
        }
        if (q0 == null) {
            ot6.d0(this.b).e1("EmojiAnimations", false, true);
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
            ((bw3) arrayList.get(i)).r.K();
            if (((bw3) arrayList.get(i)).j != null) {
                ((bw3) arrayList.get(i)).j.d(this.H);
            }
            i++;
        }
    }

    public final boolean d(String str, int i, TLRPC.Document document, y57 y57Var, int i2, boolean z, boolean z2, float f, float f2, boolean z3) {
        Random random;
        long j;
        TLRPC.Document document2;
        int abs;
        TLRPC.VideoSize F1;
        boolean z4;
        ih3 ih3Var;
        int i3 = i2;
        boolean z5 = y57Var != null && y57Var.V3();
        boolean z6 = (y57Var == null || y57Var.M0() == null) ? false : true;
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
                            if (w21Var != null && w21Var.b == y57Var.e1()) {
                                return false;
                            }
                            TLRPC.InputStickerSet j1 = y57.j1(y57Var.k);
                            TLRPC.TL_messages_stickerSet q0 = j1.short_name != null ? ot6.d0(this.b).q0(j1.short_name) : null;
                            if (q0 == null) {
                                q0 = ot6.d0(this.b).p0(j1.id);
                            }
                            if (q0 != null) {
                                o(q0, y57Var);
                                return false;
                            }
                            TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
                            tL_messages_getStickerSet.stickerset = j1;
                            ConnectionsManager.getInstance(this.b).sendRequest(tL_messages_getStickerSet, new pl(this, y57Var, (byte) 29));
                            return false;
                        }
                        if (i5 >= 4) {
                            return false;
                        }
                        Random random2 = this.h;
                        if (z6) {
                            TLRPC.TL_availableEffect M0 = y57Var.M0();
                            TLRPC.messages_AvailableEffects E0 = ce7.s1(this.b).E0();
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
                                F1 = y57.F1(document2);
                                z5 = F1 != null;
                            }
                            F1 = null;
                        } else {
                            random = random2;
                            j = 0;
                            if (z5) {
                                document2 = y57Var.F0();
                                F1 = y57.F1(y57Var.F0());
                            } else {
                                if (y57Var == null || !y57Var.F2()) {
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
                        bw3 bw3Var = new bw3();
                        bw3Var.h = z5;
                        bw3Var.i = z6;
                        if (!z6) {
                            bw3Var.f = ((random.nextInt() % 101) / 100.0f) * (f / 4.0f);
                            bw3Var.g = ((random.nextInt() % 101) / 100.0f) * (f2 / 4.0f);
                        }
                        bw3Var.p = i;
                        bw3Var.q = document2;
                        bw3Var.m = z3;
                        ImageReceiver imageReceiver = bw3Var.r;
                        imageReceiver.u0 = true;
                        imageReceiver.t0 = z;
                        if (kha.o() > 1) {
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
                            io5 b = io5.b(document2);
                            StringBuilder sb = new StringBuilder();
                            sb.append(intValue);
                            sb.append("_");
                            imageReceiver.w1 = ck9.l(sb, bw3Var.p, "_");
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(f3);
                            sb2.append("_");
                            sb2.append(f3);
                            sb2.append(z9 ? "_pcache" : "");
                            bw3Var.r.d0(b, sb2.toString(), null, "tgs", this.c, 1);
                            imageReceiver.h1 = new aw3(this, bw3Var, z, y57Var);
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
                                imageReceiver.w1 = ck9.l(sb3, bw3Var.p, "_");
                            }
                            bw3Var.q = document2;
                            io5 d = io5.d(F1, document2);
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append(f4);
                            sb4.append("_");
                            sb4.append(f4);
                            sb4.append(z10 ? "_pcache" : "");
                            bw3Var.r.d0(d, sb4.toString(), null, "tgs", this.c, 1);
                        }
                        imageReceiver.m0(ConnectionsManager.DEFAULT_DATACENTER_ID);
                        imageReceiver.M(0);
                        if (imageReceiver.y() != null) {
                            if (bw3Var.h) {
                                imageReceiver.y().I(0, false, true);
                            }
                            imageReceiver.y().start();
                        }
                        arrayList2.add(bw3Var);
                        imageReceiver.I();
                        FrameLayout frameLayout = this.H;
                        imageReceiver.p0(frameLayout);
                        frameLayout.invalidate();
                        if (z && !z8 && pdc.h(this.b).n != this.J) {
                            int i10 = this.r;
                            if (i10 != 0 && i10 != i && (ih3Var = this.E) != null) {
                                gl.r(ih3Var);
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
                            ih3 ih3Var2 = this.E;
                            if (ih3Var2 != null) {
                                gl.r(ih3Var2);
                                this.E = null;
                            }
                            ih3 ih3Var3 = new ih3(this, (byte) 27);
                            this.E = ih3Var3;
                            gl.e3(ih3Var3, 500L);
                        }
                        if (!z2) {
                            return true;
                        }
                        ce7.s1(this.b).P4(11, 0, this.J, this.K, str);
                        return true;
                    }
                    if (((bw3) arrayList2.get(i4)).p == i) {
                        i5++;
                        if (!z6 && (((bw3) arrayList2.get(i4)).r.y() == null || ((bw3) arrayList2.get(i4)).r.y().t())) {
                            return false;
                        }
                    }
                    if (((bw3) arrayList2.get(i4)).q != null && document != null && ((bw3) arrayList2.get(i4)).q.id == document.id) {
                        i6++;
                    }
                    i4++;
                }
            }
        }
        return false;
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Integer D1;
        if (i == ep7.y0) {
            if ("EmojiAnimations".equals((String) objArr[0])) {
                b();
                return;
            }
            return;
        }
        int i3 = ep7.W4;
        long j = this.J;
        if (i != i3) {
            if (i == 2 && (D1 = ce7.s1(this.b).D1(j, this.K)) != null && D1.intValue() == 5) {
                ut4 ut4Var = this.F;
                if (ut4Var != null) {
                    gl.r(ut4Var);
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
                            gl.e3(new zv3(this, i4, jSONObject.optInt("i", 1) - 1), (long) (jSONObject.optDouble("t", 0.0d) * 1000.0d));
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
        y57 y57Var;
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
            bw3 bw3Var = (bw3) arrayList.get(i);
            if (this.a != null) {
                bw3Var.c = false;
                int i2 = 0;
                while (true) {
                    if (i2 >= this.I.getChildCount()) {
                        f = 3.0f;
                        f2 = 2.0f;
                        f3 = 0.0f;
                        break;
                    }
                    View childAt = this.I.getChildAt(i2);
                    if (childAt instanceof ec2) {
                        ec2 ec2Var = (ec2) childAt;
                        y57Var = ec2Var.getMessageObject();
                        imageReceiver = ec2Var.getPhotoImage();
                    } else if (childAt instanceof fl1) {
                        fl1 fl1Var = (fl1) childAt;
                        y57Var = fl1Var.getMessageObject();
                        imageReceiver = fl1Var.getPhotoImage();
                    } else {
                        imageReceiver = null;
                        y57Var = null;
                    }
                    if (y57Var == null || y57Var.e1() != bw3Var.p) {
                        i2++;
                    } else {
                        bw3Var.c = true;
                        float x = childAt.getX() + this.I.getX();
                        float y = childAt.getY() + this.I.getY();
                        f3 = childAt.getY();
                        f = 3.0f;
                        float f4 = imageReceiver.N0;
                        bw3Var.d = f4;
                        f2 = 2.0f;
                        bw3Var.e = imageReceiver.O0;
                        if (bw3Var.i && (childAt instanceof ec2)) {
                            ec2 ec2Var2 = (ec2) childAt;
                            float f5 = (f() * gl.p) / 1.3f;
                            float f6 = f5 / 3.0f;
                            bw3Var.d = f6;
                            bw3Var.e = f6;
                            float f7 = f5 / 2.0f;
                            bw3Var.a = Utilities.i((ec2Var2.getTimeX() + x) - f7, gl.q.x - f5, 0.0f);
                            bw3Var.b = (ec2Var2.getTimeY() + y) - f7;
                        } else {
                            boolean z = bw3Var.h;
                            float f8 = x + imageReceiver.L0;
                            if (z) {
                                bw3Var.a = f8;
                                bw3Var.b = y + imageReceiver.M0;
                            } else {
                                float f9 = y + imageReceiver.M0;
                                float M2 = bw3Var.m ? ((-f4) * 2.0f) + gl.M(24.0f) + f8 : (-gl.M(24.0f)) + f8;
                                float f10 = f9 - imageReceiver.N0;
                                bw3Var.a = M2;
                                bw3Var.b = f10;
                            }
                        }
                    }
                }
                if (!bw3Var.c || bw3Var.e + f3 < this.a.Q9 || f3 > this.I.getMeasuredHeight() - this.a.Za) {
                    bw3Var.n = true;
                }
                if (bw3Var.h) {
                    float f11 = bw3Var.e / f2;
                    boolean z2 = ((float) this.I.getMeasuredHeight()) - f3 <= f11;
                    boolean z3 = (f3 - this.a.Q9) + f11 <= 0.0f;
                    if (z2 || z3) {
                        bw3Var.n = true;
                    }
                }
                if (bw3Var.n) {
                    float f12 = bw3Var.o;
                    if (f12 != 1.0f) {
                        float i3 = Utilities.i(f12 + 0.10666667f, 1.0f, 0.0f);
                        bw3Var.o = i3;
                        bw3Var.r.setAlpha(1.0f - i3);
                        this.a.m1.invalidate();
                    }
                }
            } else {
                f = 3.0f;
                f2 = 2.0f;
                g(bw3Var);
            }
            boolean z4 = !bw3Var.l && bw3Var.n;
            if (!z4) {
                if (!bw3Var.h || bw3Var.i) {
                    xl xlVar = bw3Var.j;
                    if (xlVar != null) {
                        float f13 = bw3Var.a + bw3Var.f;
                        float f14 = bw3Var.b + bw3Var.g;
                        float f15 = bw3Var.d * f;
                        xlVar.e((int) f13, (int) f14, (int) (f13 + f15), (int) (f14 + f15));
                        bw3Var.j.b(canvas);
                    } else {
                        ImageReceiver imageReceiver2 = bw3Var.r;
                        float f16 = bw3Var.a + bw3Var.f;
                        float f17 = bw3Var.b + bw3Var.g;
                        float f18 = bw3Var.d * f;
                        imageReceiver2.i0(f16, f17, f18, f18);
                        if (bw3Var.m) {
                            bw3Var.r.h(canvas, null);
                        } else {
                            canvas.save();
                            canvas.scale(-1.0f, 1.0f, bw3Var.r.r(), bw3Var.r.s());
                            bw3Var.r.h(canvas, null);
                            canvas.restore();
                        }
                    }
                } else {
                    float f19 = bw3Var.e;
                    float f20 = 1.49926f * f19;
                    float f21 = 0.0546875f * f20;
                    float f22 = (((f19 / f2) + bw3Var.b) - (f20 / f2)) - (0.00279f * f20);
                    boolean z5 = bw3Var.m;
                    ImageReceiver imageReceiver3 = bw3Var.r;
                    float f23 = bw3Var.a;
                    if (z5) {
                        imageReceiver3.i0(((f23 + bw3Var.d) - f20) + f21, f22, f20, f20);
                    } else {
                        imageReceiver3.i0(f23 - f21, f22, f20, f20);
                    }
                    if (bw3Var.m) {
                        bw3Var.r.h(canvas, null);
                    } else {
                        canvas.save();
                        canvas.scale(-1.0f, 1.0f, bw3Var.r.r(), bw3Var.r.s());
                        bw3Var.r.h(canvas, null);
                        canvas.restore();
                    }
                }
            }
            xl xlVar2 = bw3Var.j;
            boolean c = xlVar2 != null ? xlVar2.c() : bw3Var.l && bw3Var.r.y() != null && bw3Var.r.y().b0 >= bw3Var.r.y().e[0] + (-2);
            if (bw3Var.o == 1.0f || c || z4) {
                bw3 bw3Var2 = (bw3) this.G.remove(i);
                if (bw3Var.h && bw3Var.r.y() != null) {
                    bw3Var2.r.y().I(0, true, true);
                }
                bw3Var2.r.K();
                xl xlVar3 = bw3Var2.j;
                if (xlVar3 != null) {
                    xlVar3.d(this.H);
                }
                i--;
            } else if (bw3Var.r.y() != null && bw3Var.r.y().l0) {
                bw3Var.l = true;
            } else if (bw3Var.r.y() != null && !bw3Var.r.y().l0) {
                bw3Var.r.y().I(0, true, false);
                bw3Var.r.y().start();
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
        ep7.f(this.b).b(this, ep7.y0);
        ep7.f(this.b).b(this, ep7.W4);
        ep7.f(this.b).b(this, 2);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.G;
            if (i >= arrayList.size()) {
                return;
            }
            ((bw3) arrayList.get(i)).r.I();
            if (((bw3) arrayList.get(i)).j != null) {
                ((bw3) arrayList.get(i)).j.f(this.H);
            }
            i++;
        }
    }

    public final void j() {
        int i = 0;
        this.n = false;
        ep7.f(this.b).n(this, ep7.y0);
        ep7.f(this.b).n(this, ep7.W4);
        ep7.f(this.b).n(this, 2);
        while (true) {
            ArrayList arrayList = this.G;
            if (i >= arrayList.size()) {
                arrayList.clear();
                return;
            }
            ((bw3) arrayList.get(i)).r.K();
            if (((bw3) arrayList.get(i)).j != null) {
                ((bw3) arrayList.get(i)).j.d(this.H);
            }
            i++;
        }
    }

    public final void k(ec2 ec2Var, cv1 cv1Var, boolean z) {
        if (cv1Var.y() || ec2Var.getMessageObject() == null || ec2Var.getMessageObject().e1() < 0) {
            return;
        }
        if (ec2Var.getMessageObject().V3() || cv1Var.f != null) {
            boolean z2 = false;
            boolean n = n(ec2Var, -1, z, false);
            if (z && n) {
                String V1 = ec2Var.getMessageObject().V1();
                if (!sx3.a(V1) && !"🍑".equals(V1) && !"⚰".equals(V1) && !ec2Var.getMessageObject().V3() && !ec2Var.getMessageObject().F2()) {
                    try {
                        ec2Var.performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                }
            }
            if (ec2Var.getMessageObject().V3() || ec2Var.getEffect() != null || (!z && ec2Var.getMessageObject().o != null)) {
                ec2Var.getMessageObject().R = false;
                ec2Var.getMessageObject().k.premiumEffectWasPlayed = true;
                cv1Var.getMessagesStorage().Z1(this.J, ec2Var.getMessageObject().k);
                return;
            }
            Integer D1 = ce7.s1(this.b).D1(this.J, this.K);
            if ((D1 == null || D1.intValue() != 5) && this.F == null && n) {
                w21 w21Var = w21.x;
                if ((w21Var == null || !w21Var.m) && kha.Z0 > 0 && pdc.h(this.b).e() != cv1Var.f.id) {
                    kha.Z0--;
                    a.b.getSharedPreferences("mainconfig", 0).edit().putInt("emojiInteractionsHintCount", kha.Z0).apply();
                    b6b b6bVar = new b6b(cv1Var.getParentActivity(), null, 1, -1, ec2Var.getMessageObject().F2() ? ec2Var.getMessageObject().F0() : ot6.d0(this.b).V(ec2Var.getMessageObject().V1()), cv1Var.getResourceProvider());
                    b6bVar.c.setVisibility(8);
                    b6bVar.b.setText(yv3.m(gl.T2(sc6.a0("EmojiInteractionTapHint", null, 2131751134, cv1Var.f.first_name)), b6bVar.b.getPaint().getFontMetricsInt(), false, null, 0));
                    b6bVar.b.setTypeface(null);
                    b6bVar.b.setMaxLines(3);
                    b6bVar.b.setSingleLine(false);
                    ut4 ut4Var = new ut4(this, w21.g(cv1Var, b6bVar, 2750), z2, (byte) 7);
                    this.F = ut4Var;
                    gl.e3(ut4Var, 1500L);
                }
            }
        }
    }

    public final void l(ec2 ec2Var) {
        ArrayList arrayList;
        y57 messageObject = ec2Var.getMessageObject();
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
                ot6.d0(this.b).n1(io5.b(document), 2);
            }
        }
    }

    public final boolean n(ec2 ec2Var, int i, boolean z, boolean z2) {
        if (ec2Var == null || this.G.size() > 12) {
            return false;
        }
        y57 messageObject = ec2Var.getMessageObject();
        if (ec2Var.getEffect() == null && !ec2Var.getPhotoImage().E()) {
            return false;
        }
        String V1 = messageObject.V1();
        if (V1 == null) {
            V1 = messageObject.k.message;
        }
        if (ec2Var.getEffect() == null && V1 == null) {
            return false;
        }
        float f = ec2Var.getPhotoImage().O0;
        float f2 = ec2Var.getPhotoImage().N0;
        if (ec2Var.getEffect() != null || (f > 0.0f && f2 > 0.0f)) {
            return d(p(V1), ec2Var.getMessageObject().e1(), ec2Var.getMessageObject().F0(), messageObject, i, z, z2, f2, f, ec2Var.getMessageObject().O3());
        }
        return false;
    }

    public final void o(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, y57 y57Var) {
        cv1 cv1Var = this.a;
        if (cv1Var == null || ce7.s1(this.b).M3() || cv1Var.getParentActivity() == null) {
            return;
        }
        b6b b6bVar = new b6b(this.H.getContext(), null, 1, -1, y57Var.F0(), cv1Var.getResourceProvider());
        b6bVar.b.setText(tL_messages_stickerSet.set.title);
        b6bVar.c.setText(sc6.M0(2131746669, null));
        u21 u21Var = new u21(cv1Var.getResourceProvider(), cv1Var.getParentActivity(), true);
        b6bVar.setButton(u21Var);
        u21Var.b = new fe3(this, y57Var, (byte) 28);
        u21Var.e(sc6.M0(2131743207, null));
        w21 g = w21.g(cv1Var, b6bVar, 2750);
        g.b = y57Var.e1();
        g.j();
    }

    public void h() {
    }

    public void g(bw3 bw3Var) {
    }

    public cw3(int i, FrameLayout frameLayout) {
        this.H = frameLayout;
        this.b = i;
    }
}
