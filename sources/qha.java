// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.tasks.OnSuccessListener;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.camera.CameraController;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class qha implements es9, eo9, do9, upb, xk2, ys7, tz5, ve, w2f, khe, s65, q23, ag4, ohe, sj8, ei0, OnSuccessListener, yvb, v8b, CameraController.VideoTakeCallback, s78 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qha(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // s78
    public final w9f D1(View view, w9f w9fVar) {
        ewb ewbVar = (ewb) this.b;
        t26 J0 = an.J0(w9fVar, false);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ewbVar.w.getLayoutParams();
        marginLayoutParams.topMargin = ewbVar.c ? 0 : w9fVar.d();
        marginLayoutParams.bottomMargin = ewbVar.c ? w9fVar.a.f(2).d : w9fVar.a();
        marginLayoutParams.leftMargin = J0.a;
        marginLayoutParams.rightMargin = J0.c;
        svb svbVar = ewbVar.s;
        if (svbVar != null) {
            svbVar.requestLayout();
        }
        tvb tvbVar = ewbVar.w;
        if (tvbVar != null) {
            tvbVar.requestLayout();
        }
        return w9f.b;
    }

    @Override // tz5
    public final void N(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override // ag4
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        View view = ((ieb) this.b).b;
        if (view instanceof zn1) {
            ((zn1) view).V();
        } else {
            view.invalidate();
        }
    }

    @Override // ys7
    public final void a(String str) {
        npb storiesController;
        s1b s1bVar = ((wya) this.b).d;
        storiesController = s1bVar.getStoriesController();
        storiesController.q(s1bVar.c1, str, new qya(s1bVar, (byte) 1));
    }

    @Override // s65
    public final void b(Canvas canvas) {
        z7b z7bVar = (z7b) this.b;
        canvas.save();
        canvas.translate(z7bVar.a.getX(), z7bVar.a.getY());
        z7bVar.a.draw(canvas);
        canvas.restore();
    }

    @Override // sj8
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 15:
                jhe jheVar = (jhe) obj;
                if (i != 1) {
                    if (i != 3) {
                        jheVar.a(Boolean.FALSE, null);
                        break;
                    }
                } else {
                    jheVar.a(Boolean.TRUE, null);
                    break;
                }
                break;
            case 16:
                b55 b55Var = (b55) obj;
                if (i != 1) {
                    if (i != 3) {
                        b55Var.a(Boolean.FALSE, null);
                        break;
                    }
                } else {
                    b55Var.a(Boolean.TRUE, null);
                    break;
                }
                break;
            default:
                vi2 vi2Var = (vi2) obj;
                if (i != 1) {
                    if (i != 3) {
                        vi2Var.a(Boolean.FALSE, null);
                        break;
                    }
                } else {
                    vi2Var.a(Boolean.TRUE, null);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0120  */
    @Override // do9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(float f, float f2, int i, View view) {
        long j;
        yka ykaVar = (yka) this.b;
        LinkedHashMap linkedHashMap = ykaVar.f2;
        xka xkaVar = ykaVar.S1;
        HashSet hashSet = ykaVar.Y1;
        byte b = 3;
        if (view instanceof hod) {
            linkedHashMap.clear();
            ykaVar.Z0(true);
        } else if (view instanceof jla) {
            jla jlaVar = (jla) view;
            TLRPC.User user = jlaVar.getUser();
            TLRPC.Chat chat = jlaVar.getChat();
            long j2 = user != null ? user.id : -chat.id;
            if (hashSet.contains(Long.valueOf(j2))) {
                hashSet.remove(Long.valueOf(j2));
            } else {
                hashSet.add(Long.valueOf(j2));
                Long valueOf = Long.valueOf(j2);
                if (user == null) {
                    user = chat;
                }
                linkedHashMap.put(valueOf, user);
            }
            if (hashSet.size() != 11 || ykaVar.l2 != 1) {
                j = 1;
                if (hashSet.size() != jq0.g() + 1 || ykaVar.l2 != 2) {
                    xkaVar.b(true, hashSet, new tka(ykaVar, (byte) 1), null);
                    ykaVar.e1(true, false);
                    if (chat != null && !yg2.t0(chat) && hashSet.contains(Long.valueOf(j2))) {
                        Context context = ykaVar.q1.getContext();
                        krd krdVar = ykaVar.K0;
                        l6a l6aVar = new l6a(ykaVar, j2, b);
                        tka tkaVar = new tka(ykaVar, (byte) 2);
                        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, context);
                        boolean V = yg2.V(chat);
                        String M0 = qo6.M0(V ? 2131753352 : 2131753350, null);
                        df dfVar = alertDialog$Builder.a;
                        dfVar.V = M0;
                        dfVar.X = qo6.M0(V ? 2131753351 : 2131753349, null);
                        alertDialog$Builder.j(qo6.M0(2131754479, "Add"), new n(atomicBoolean, tkaVar, (byte) 19));
                        alertDialog$Builder.g(qo6.M0(2131752532, "Cancel"), new oga((byte) 8));
                        alertDialog$Builder.i(new bh(atomicBoolean, l6aVar, (byte) 4));
                        alertDialog$Builder.o();
                    } else if (chat != null) {
                        ykaVar.U0();
                    }
                    if (view instanceof ala) {
                        return;
                    }
                    long hashCode = ((ala) view).getCountry().default_name.hashCode();
                    if (hashSet.contains(Long.valueOf(hashCode))) {
                        hashSet.remove(Long.valueOf(hashCode));
                    } else {
                        hashSet.add(Long.valueOf(hashCode));
                    }
                    if (hashSet.size() == jq0.i() + j && ykaVar.l2 == 3) {
                        hashSet.remove(Long.valueOf(hashCode));
                        ykaVar.b1();
                        return;
                    }
                    xkaVar.b(true, hashSet, new tka(ykaVar, (byte) 3), ykaVar.e2);
                    if (TextUtils.isEmpty(ykaVar.h2)) {
                        ykaVar.e1(true, false);
                        return;
                    }
                    ykaVar.h2 = null;
                    xkaVar.setText("");
                    ykaVar.e1(false, false);
                    ykaVar.e1(true, true);
                    return;
                }
            }
            hashSet.remove(Long.valueOf(j2));
            ykaVar.b1();
            return;
        }
        j = 1;
        if (view instanceof ala) {
        }
    }

    @Override // eo9
    public final boolean e(int i, View view) {
        return ((pka) this.b).V0(i, view);
    }

    @Override // xk2
    public final void f() {
        exa exaVar = (exa) this.b;
        float progress = 1.0f - (exaVar.d.getProgress() * 0.143f);
        vg0 vg0Var = exaVar.a;
        vg0Var.setScaleX(progress);
        vg0Var.setScaleY(progress);
        exaVar.invalidate();
    }

    @Override // upb
    public final void g(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                dma dmaVar = (dma) obj;
                if (dmaVar != null) {
                    dmaVar.c();
                    break;
                }
                break;
            default:
                fpb fpbVar = (fpb) obj;
                if (z) {
                    fpbVar.p(30, false);
                    break;
                }
                break;
        }
    }

    @Override // khe
    public final Object h(Integer num, Object obj) {
        return (CharSequence) ((vb) this.b).a((Integer) obj);
    }

    @Override // v8b
    public final void i(r8b r8bVar, float f, float f2) {
        oqb oqbVar = (oqb) this.b;
        if (oqbVar.v.y) {
            return;
        }
        r8bVar.q = new nqb(oqbVar, (byte) 2);
        float sqrt = (float) Math.sqrt(Math.pow(r0.getHeight(), 2.0d) + Math.pow(r0.getWidth(), 2.0d));
        ArrayList arrayList = oqbVar.i;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((r8b) obj).j(f, f2, sqrt, false);
        }
    }

    @Override // ohe
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        e T;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 14:
                ((sgb) obj3).S((ArrayList) obj, (Integer) obj2, (Long) number, (ArrayList) serializable, (ArrayList) serializable2);
                break;
            default:
                tib tibVar = (tib) obj3;
                lce lceVar = (lce) obj;
                Object obj4 = lceVar.H;
                if (!(obj4 instanceof TL_stars.StarsTransaction)) {
                    if ((obj4 instanceof TL_wallet.walletTransaction) && (T = LaunchActivity.T()) != null) {
                        T.presentFragment(new pxe());
                        break;
                    }
                } else {
                    wib.t1(tibVar.getContext(), false, 0L, tibVar.c, (TL_stars.StarsTransaction) lceVar.H, tibVar.b);
                    break;
                }
                break;
        }
    }

    @Override // w2f
    public final void k(int i, int i2) {
        b6b b6bVar = (b6b) this.b;
        b6bVar.x = i;
        b6bVar.y = i2;
        y5b y5bVar = b6bVar.P;
        if (y5bVar != null) {
            y5bVar.invalidate();
        }
    }

    @Override // yvb
    public final void l(float f, Canvas canvas, RectF rectF, boolean z) {
        Path path = (Path) this.b;
        if (z) {
            return;
        }
        path.rewind();
        float pow = (float) Math.pow(f, 2.0d);
        path.addCircle((rectF.right + an.M(7.0f)) - (an.M(14.0f) * pow), (rectF.bottom + an.M(7.0f)) - (an.M(14.0f) * pow), an.M(11.0f), Path.Direction.CW);
        canvas.clipPath(path, Region.Op.DIFFERENCE);
    }

    @Override // q23
    public final void m(long j) {
        ((udb) this.b).g();
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                ((w3b) obj).getMessagesController().Q3(1);
                break;
            case 23:
                dob dobVar = (dob) obj;
                dobVar.e.presentFragment(new StickersActivity(dobVar.d ? 1 : 0, null));
                dfVar.dismiss();
                break;
            default:
                an.x1((eob) obj);
                dfVar.dismiss();
                break;
        }
    }

    @Override // org.telegram.messenger.camera.CameraController.VideoTakeCallback
    public final void onFinishVideoRecording(String str, long j) {
        lub lubVar = (lub) this.b;
        lvb lvbVar = lubVar.a;
        hn9 hn9Var = lvbVar.S0;
        int i = lvbVar.c;
        if (hn9Var != null) {
            hn9Var.g(true);
        }
        if (lvbVar.q0()) {
            lvbVar.s.d();
        }
        if (lvbVar.K1 == null || lvbVar.F0 == null) {
            return;
        }
        lvbVar.U1 = false;
        lvbVar.V1 = false;
        ff1 ff1Var = lvbVar.G0;
        if (ff1Var != null) {
            ff1Var.g(false);
        }
        if (j <= 800) {
            lvbVar.f(false, true);
            lvbVar.d0(false);
            lvbVar.N0.b(false, true);
            hn9 hn9Var2 = lvbVar.S0;
            if (hn9Var2 != null) {
                hn9Var2.g(true);
            }
            try {
                lvbVar.K1.delete();
                lvbVar.K1 = null;
            } catch (Exception e) {
                mk4.g(e, true);
            }
            if (str != null) {
                try {
                    new File(str).delete();
                    return;
                } catch (Exception e2) {
                    mk4.g(e2, true);
                    return;
                }
            }
            return;
        }
        lvbVar.i0(false, true);
        urb o = urb.o(lvbVar.K1, str, j);
        o.J0 = lvbVar.z0;
        o.K0 = lvbVar.A0;
        o.A();
        lvbVar.f(false, true);
        lvbVar.d0(false);
        lvbVar.N0.b(false, true);
        hn9 hn9Var3 = lvbVar.S0;
        if (hn9Var3 != null) {
            hn9Var3.g(true);
        }
        if (!lvbVar.E0.i()) {
            lvbVar.O1 = o;
            rtb.a(i, o);
            lvbVar.P1 = false;
            int videoWidth = lvbVar.F0.getVideoWidth();
            int videoHeight = lvbVar.F0.getVideoHeight();
            if (videoWidth > 0 && videoHeight > 0) {
                urb urbVar = lvbVar.O1;
                urbVar.k0 = videoWidth;
                urbVar.l0 = videoHeight;
                urbVar.z();
            }
            lvbVar.K(new jub(lubVar, (byte) 3), 0L);
            return;
        }
        lvbVar.K1 = null;
        o.P = 1.0f;
        if (lvbVar.E0.l(o)) {
            urb a = urb.a(lvbVar.E0.getLayout(), lvbVar.E0.getContent());
            lvbVar.O1 = a;
            rtb.a(i, a);
            lvbVar.P1 = false;
            int videoWidth2 = lvbVar.F0.getVideoWidth();
            int videoHeight2 = lvbVar.F0.getVideoHeight();
            if (videoWidth2 > 0 && videoHeight2 > 0) {
                urb urbVar2 = lvbVar.O1;
                urbVar2.k0 = videoWidth2;
                urbVar2.l0 = videoHeight2;
                urbVar2.z();
            }
        }
        lvbVar.m0(true);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 20:
                f91 f91Var = (f91) obj2;
                dyb dybVar = (dyb) obj;
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < dybVar.a.size(); i++) {
                    cyb cybVar = (cyb) dybVar.a.get(i);
                    tmb tmbVar = new tmb();
                    tmbVar.a = cybVar.a;
                    tmbVar.b = cybVar.d;
                    tmbVar.c = cybVar.e;
                    tmbVar.d = cybVar.b;
                    tmbVar.e = cybVar.c;
                    arrayList.add(tmbVar);
                }
                f91Var.a(arrayList);
                break;
            default:
                umb umbVar = (umb) obj2;
                List list = (List) obj;
                if (list.size() <= 0) {
                    mk4.b("objimg: no objects");
                    break;
                } else {
                    int i2 = ((ny5) list.get(0)).c;
                    String[] strArr = v2h.a;
                    String str = null;
                    if (strArr == null) {
                        strArr = new String[]{"👥", "🔥", "📚", "🏔", "🧊", "🍱", null, "🚰", "🧸", "🗿", "🍔", "🚜", "🛷", "🐠", "🎪", null, "🪑", "🧔", "🌉", "🩰", "🐦", "🚣", "🏞", null, "🏭", "🎓", "🍶", "🌿", "🌸", "🛋", "😎", "🏗", "🎡", "🐠", "🤿", "🐶", "⛵", "🎨", "🏆", "🧗", "🏸", "🦁", "🚲", "🏟", null, "⛵", "🙂", "🏄", "🍟", "🌇", "🌭", "🩳", "🚌", "🐂", "🌌", "🐹", "🪨", "👥", "👗", "👣", null, "🐻", "🍽", "🗼", "🧱", "🗑", "👤", "🏄", "👙", "🎢", "🏕", "🎠", "🚽", "😆", "🎈", "🎤", "👗", "🚧", "📦", "🐠", "🧺", "🌼", "🛒", "🥊", "💍", "💎", "🎰", "🚗", "🪜", "💻", "🍳", "📽️", "🪑", "🖼", "🍷", "🚢", "🛳", "👥", "🧗", "🕳", "👔", "🛠", "🌊", "🤡", "🎉", "🚴", "☄️", "🎓", "🏟", "🎄", "⛪", "🕰", "👨", "🐄", "🌴", "🖥", "🥌", "🍲", "🐱", "🧃", "🍚", null, "👥", "🏙", null, "🧸", "🍪", "🟩", "🕎", "🧶", "🛹", "✂️", "💅", "🥤", "🍴", "📜", null, "👘", "🧸", "📱", "🚦", "❄️", "🇵🇷", "⛓", "💃", "🏜", "🎅", "🦃", "🤵", "👄", "🏜", "🦕", "👳\u200d♂️", "🔥", "🛏", "🥽", "🐉", "🛋", "🛷", "🧢", "📋", "🎩", "🍨", "🐎", "🧶", "👕", "🧣", "🏖", "⚽", "🖤", "🎧", "🏛", "🚘", "🛹", "🦢", "🍖", "🥅", "🧁", "🐕", "🚤", "🌳", "☕", "⚽", "🧸", "🍲", "🧍", "📖", "🍉", "🍜", "✨", "💼", "🌳", "🐕", "🌲", "🚩", "⛵", "🦶", "🧥", null, "🛏", null, "🛁", "🗻", "🤸\u200d♀️", "👂", "🌸", "🐚", "👵", "🏛", "👁️", "🛏", "⚖️", "🎒", "🐎", "✨", "🛸", "💇", "🧸", "👥", "🪟", "🌟", "🐱", "🐄", "🐞", "❄️", "💍", "🚪", "💎", "🧶", "🏺", "🧥", "❤️", "💪", "🏍", "💰", "🕌", "🍽", "💃", "🛶", "🏖", "🧾", "🏞", "🚨", "🐴", "🧥", "📯", "⌚", "🧱", "🤿", "👖", "🏊", "🎸", "🎭", "🤘", "🌕", "🧥", "💍", "📱", "🪖", "🍽", "🎉", "🌌", "📰", "🗞", null, "🎹", "🪴", "🛂", "🐧", "🐕", "🏰", "🏵", "🏇", "📝", "🎶", "⛵", "🍕", "🐾", "🧵", "🐦", "🛹", "🏄", "🏉", "💄", "🏞", "🏁", "🚣", "🛣", "🏃", "🛋", "🏠", "⭐", "🏅", "👟", "🚤", "🪐", "😴", "🤲", "🏊", "🏫", "🍣", "🛋", "🦸", "😎", "⛷", "🚢", "🎵", "📚", "🏙", "🌋", "📺", "🐎", "💉", "🚆", "🚪", "🥤", "🚗", "👜", "💡", "🎫", "🍷", "🍗", "🎡", "🏄", "💻", null, null, "🏡", "🎣", "❤️", "🌱", "☕", "🍞", "🏖", null, "🏛", "🚁", "⛰", "🦆", "🌱", "🐢", "🐊", "🎶", "👟", "🧶", "💍", "🎤", "🎡", "🏂", "🚤", "🧱", "🚀", "🏠", "🏖", "🌈", "🌿", "👨", "🌷", "👗", "🏞", "🐶", "🦸", "🌸", "🍽", "🔊", "⛪", "🏢", "✈️", "🐾", "🐂", "🪑", "🛕", "🦋", "👠", "🏃", "🪡", "🍳", "🏰", "🌌", "🐛", "🏎", null, "✈️", "🚣", "🧵", "🤵", "🎢", "🍲", "🥦", "🚲", "👖", "🪴", "🗄", "🎂", "💺", "✈️", null, "🌫", "🎆", "🚜", "🦭", "📚", "💇", "⚡", "🚐", "🐱", "🚗", "👖", "🌾", "🤿", "☔", "🛣", "⛵", "🐶", "🔳", "🍽", "👰", "💧", null, "🍴", "🚙", "👶", "👓", "🚗", "✈️", "✋", "🐎", "🏞", "🍽", "⚾", "🍷", "👰", "🌿", "🥧", "🎒", "🃏", "🦹", "🪖", "🛶", "🤳", "🛺", "🏚", "🏹", "🚀", null, "⛈", "⛑"};
                        v2h.a = strArr;
                    }
                    if (i2 >= 0 && i2 < strArr.length) {
                        str = strArr[i2];
                    }
                    umbVar.g0 = str;
                    StringBuilder sb = new StringBuilder("objimg: detected #");
                    sb.append(((ny5) list.get(0)).c);
                    sb.append(" ");
                    sb.append(umbVar.g0);
                    sb.append(" ");
                    de9.r(((ny5) list.get(0)).a, sb);
                    p24.g(umbVar.g0);
                    break;
                }
                break;
        }
    }

    @Override // es9
    public final void r(long j, te8 te8Var) {
        m3g.a(j, te8Var, ((rha) this.b).c);
    }

    @Override // do9
    public final boolean u(View view) {
        return false;
    }

    @Override // tz5
    public final void v(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override // tz5
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        int s;
        vh7 vh7Var;
        qj9 x;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                v1b v1bVar = (v1b) obj;
                ImageReceiver imageReceiver2 = v1bVar.d;
                ImageReceiver imageReceiver3 = v1bVar.c;
                if (z && !z2 && (vh7Var = v1bVar.n) != null && vh7Var.C2() && imageReceiver3.m() != null) {
                    if (imageReceiver2.m() != null) {
                        imageReceiver2.m().recycle();
                    }
                    imageReceiver2.e0(Utilities.D(imageReceiver3.m(), false));
                }
                if (z && !z2 && v1bVar.A0 && imageReceiver3.m() != null) {
                    int K0 = an.K0(imageReceiver3.m());
                    v1bVar.a = K0;
                    CheckBoxBase checkBoxBase = v1bVar.V;
                    if (checkBoxBase != null && checkBoxBase.x != (s = ord.s(K0, ord.q1(0.25f, -1)))) {
                        checkBoxBase.x = s;
                        checkBoxBase.b();
                        break;
                    }
                }
                break;
            default:
                fnb fnbVar = (fnb) obj;
                if (z && !z2 && (x = imageReceiver.x()) != null) {
                    fnbVar.q(x);
                    break;
                }
                break;
        }
    }

    private final void s(ImageReceiver imageReceiver) {
    }

    private final void t(ImageReceiver imageReceiver) {
    }

    private final void n(int i, Drawable drawable) {
    }

    private final void p(int i, Drawable drawable) {
    }

    @Override // ag4
    public final void e0(float f, int i) {
    }

    @Override // do9
    public final void q(View view, float f, float f2) {
    }
}
