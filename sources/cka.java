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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class cka implements jn9, bpb, el2, os7, xz5, we, gid, wwc, v65, w23, fg4, axc, vi8, hi0, OnSuccessListener, hvb, d8b, CameraController.VideoTakeCallback, a78, ly2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cka(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // xz5
    public final void A(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override // jn9
    public final boolean G(View view) {
        return false;
    }

    @Override // os7
    public final void a(String str) {
        uob storiesController;
        a1b a1bVar = ((fya) this.b).d;
        storiesController = a1bVar.getStoriesController();
        storiesController.q(a1bVar.c1, str, new zxa(a1bVar, (byte) 1));
    }

    @Override // ly2
    public final void accept(Object obj) {
        ((v06) this.b).c((p93) obj);
    }

    @Override // v65
    public final void b(Canvas canvas) {
        h7b h7bVar = (h7b) this.b;
        canvas.save();
        canvas.translate(h7bVar.a.getX(), h7bVar.a.getY());
        h7bVar.a.draw(canvas);
        canvas.restore();
    }

    @Override // vi8
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 13:
                vwc vwcVar = (vwc) obj;
                if (i != 1) {
                    if (i != 3) {
                        vwcVar.a(Boolean.FALSE, null);
                        break;
                    }
                } else {
                    vwcVar.a(Boolean.TRUE, null);
                    break;
                }
                break;
            case 14:
                e55 e55Var = (e55) obj;
                if (i != 1) {
                    if (i != 3) {
                        e55Var.a(Boolean.FALSE, null);
                        break;
                    }
                } else {
                    e55Var.a(Boolean.TRUE, null);
                    break;
                }
                break;
            default:
                cj2 cj2Var = (cj2) obj;
                if (i != 1) {
                    if (i != 3) {
                        cj2Var.a(Boolean.FALSE, null);
                        break;
                    }
                } else {
                    cj2Var.a(Boolean.TRUE, null);
                    break;
                }
                break;
        }
    }

    @Override // gid
    public final void d(int i, int i2) {
        j5b j5bVar = (j5b) this.b;
        j5bVar.x = i;
        j5bVar.y = i2;
        g5b g5bVar = j5bVar.P;
        if (g5bVar != null) {
            g5bVar.invalidate();
        }
    }

    @Override // el2
    public final void e() {
        mwa mwaVar = (mwa) this.b;
        float progress = 1.0f - (mwaVar.d.getProgress() * 0.143f);
        yg0 yg0Var = mwaVar.a;
        yg0Var.setScaleX(progress);
        yg0Var.setScaleY(progress);
        mwaVar.invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0120  */
    @Override // jn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(float f, float f2, int i, View view) {
        long j;
        fka fkaVar = (fka) this.b;
        LinkedHashMap linkedHashMap = fkaVar.f2;
        eka ekaVar = fkaVar.S1;
        HashSet hashSet = fkaVar.Y1;
        byte b = 3;
        if (view instanceof w3c) {
            linkedHashMap.clear();
            fkaVar.Z0(true);
        } else if (view instanceof qka) {
            qka qkaVar = (qka) view;
            TLRPC.User user = qkaVar.getUser();
            TLRPC.Chat chat = qkaVar.getChat();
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
            if (hashSet.size() != 11 || fkaVar.l2 != 1) {
                j = 1;
                if (hashSet.size() != mq0.g() + 1 || fkaVar.l2 != 2) {
                    ekaVar.b(true, hashSet, new zja(fkaVar, (byte) 1), null);
                    fkaVar.e1(true, false);
                    if (chat != null && !fh2.t0(chat) && hashSet.contains(Long.valueOf(j2))) {
                        Context context = fkaVar.q1.getContext();
                        z6c z6cVar = fkaVar.K0;
                        t5a t5aVar = new t5a(fkaVar, j2, b);
                        zja zjaVar = new zja(fkaVar, (byte) 2);
                        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, context);
                        boolean V = fh2.V(chat);
                        String M0 = uo6.M0(V ? 2131753352 : 2131753350, null);
                        ef efVar = alertDialog$Builder.a;
                        efVar.V = M0;
                        efVar.X = uo6.M0(V ? 2131753351 : 2131753349, null);
                        alertDialog$Builder.j(uo6.M0(2131754479, "Add"), new n(atomicBoolean, zjaVar, (byte) 19));
                        alertDialog$Builder.g(uo6.M0(2131752532, "Cancel"), new wfa((byte) 8));
                        alertDialog$Builder.i(new ch(atomicBoolean, t5aVar, (byte) 4));
                        alertDialog$Builder.o();
                    } else if (chat != null) {
                        fkaVar.U0();
                    }
                    if (view instanceof hka) {
                        return;
                    }
                    long hashCode = ((hka) view).getCountry().default_name.hashCode();
                    if (hashSet.contains(Long.valueOf(hashCode))) {
                        hashSet.remove(Long.valueOf(hashCode));
                    } else {
                        hashSet.add(Long.valueOf(hashCode));
                    }
                    if (hashSet.size() == mq0.i() + j && fkaVar.l2 == 3) {
                        hashSet.remove(Long.valueOf(hashCode));
                        fkaVar.b1();
                        return;
                    }
                    ekaVar.b(true, hashSet, new zja(fkaVar, (byte) 3), fkaVar.e2);
                    if (TextUtils.isEmpty(fkaVar.h2)) {
                        fkaVar.e1(true, false);
                        return;
                    }
                    fkaVar.h2 = null;
                    ekaVar.setText("");
                    fkaVar.e1(false, false);
                    fkaVar.e1(true, true);
                    return;
                }
            }
            hashSet.remove(Long.valueOf(j2));
            fkaVar.b1();
            return;
        }
        j = 1;
        if (view instanceof hka) {
        }
    }

    @Override // d8b
    public final void g(z7b z7bVar, float f, float f2) {
        wpb wpbVar = (wpb) this.b;
        if (wpbVar.v.y) {
            return;
        }
        z7bVar.q = new vpb(wpbVar, (byte) 2);
        float sqrt = (float) Math.sqrt(Math.pow(r0.getHeight(), 2.0d) + Math.pow(r0.getWidth(), 2.0d));
        ArrayList arrayList = wpbVar.i;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((z7b) obj).j(f, f2, sqrt, false);
        }
    }

    @Override // bpb
    public final void h(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                lla llaVar = (lla) obj;
                if (llaVar != null) {
                    llaVar.c();
                    break;
                }
                break;
            default:
                nob nobVar = (nob) obj;
                if (z) {
                    nobVar.p(30, false);
                    break;
                }
                break;
        }
    }

    @Override // wwc
    public final Object i(Integer num, Object obj) {
        return (CharSequence) ((vb) this.b).a((Integer) obj);
    }

    @Override // hvb
    public final void j(float f, Canvas canvas, RectF rectF, boolean z) {
        Path path = (Path) this.b;
        if (z) {
            return;
        }
        path.rewind();
        float pow = (float) Math.pow(f, 2.0d);
        path.addCircle((rectF.right + cn.M(7.0f)) - (cn.M(14.0f) * pow), (rectF.bottom + cn.M(7.0f)) - (cn.M(14.0f) * pow), cn.M(11.0f), Path.Direction.CW);
        canvas.clipPath(path, Region.Op.DIFFERENCE);
    }

    @Override // w23
    public final void l(long j) {
        ((bdb) this.b).g();
    }

    @Override // axc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        e T;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 12:
                ((zfb) obj3).S((ArrayList) obj, (Integer) obj2, (Long) number, (ArrayList) serializable, (ArrayList) serializable2);
                break;
            case 16:
                bib bibVar = (bib) obj3;
                yrc yrcVar = (yrc) obj;
                Object obj4 = yrcVar.H;
                if (!(obj4 instanceof TL_stars.StarsTransaction)) {
                    if ((obj4 instanceof TL_wallet.walletTransaction) && (T = LaunchActivity.T()) != null) {
                        T.presentFragment(new ycd());
                        break;
                    }
                } else {
                    eib.t1(bibVar.getContext(), false, 0L, bibVar.c, (TL_stars.StarsTransaction) yrcVar.H, bibVar.b);
                    break;
                }
                break;
            default:
                ((dyb) obj3).h0((yrc) obj);
                break;
        }
    }

    @Override // org.telegram.messenger.camera.CameraController.VideoTakeCallback
    public final void onFinishVideoRecording(String str, long j) {
        utb utbVar = (utb) this.b;
        uub uubVar = utbVar.a;
        nm9 nm9Var = uubVar.S0;
        int i = uubVar.c;
        if (nm9Var != null) {
            nm9Var.g(true);
        }
        if (uubVar.q0()) {
            uubVar.s.d();
        }
        if (uubVar.K1 == null || uubVar.F0 == null) {
            return;
        }
        uubVar.U1 = false;
        uubVar.V1 = false;
        jf1 jf1Var = uubVar.G0;
        if (jf1Var != null) {
            jf1Var.g(false);
        }
        if (j <= 800) {
            uubVar.f(false, true);
            uubVar.d0(false);
            uubVar.N0.b(false, true);
            nm9 nm9Var2 = uubVar.S0;
            if (nm9Var2 != null) {
                nm9Var2.g(true);
            }
            try {
                uubVar.K1.delete();
                uubVar.K1 = null;
            } catch (Exception e) {
                rk4.g(e, true);
            }
            if (str != null) {
                try {
                    new File(str).delete();
                    return;
                } catch (Exception e2) {
                    rk4.g(e2, true);
                    return;
                }
            }
            return;
        }
        uubVar.i0(false, true);
        crb o = crb.o(uubVar.K1, str, j);
        o.J0 = uubVar.z0;
        o.K0 = uubVar.A0;
        o.A();
        uubVar.f(false, true);
        uubVar.d0(false);
        uubVar.N0.b(false, true);
        nm9 nm9Var3 = uubVar.S0;
        if (nm9Var3 != null) {
            nm9Var3.g(true);
        }
        if (!uubVar.E0.i()) {
            uubVar.O1 = o;
            atb.a(i, o);
            uubVar.P1 = false;
            int videoWidth = uubVar.F0.getVideoWidth();
            int videoHeight = uubVar.F0.getVideoHeight();
            if (videoWidth > 0 && videoHeight > 0) {
                crb crbVar = uubVar.O1;
                crbVar.k0 = videoWidth;
                crbVar.l0 = videoHeight;
                crbVar.z();
            }
            uubVar.K(new stb(utbVar, (byte) 3), 0L);
            return;
        }
        uubVar.K1 = null;
        o.P = 1.0f;
        if (uubVar.E0.l(o)) {
            crb a = crb.a(uubVar.E0.getLayout(), uubVar.E0.getContent());
            uubVar.O1 = a;
            atb.a(i, a);
            uubVar.P1 = false;
            int videoWidth2 = uubVar.F0.getVideoWidth();
            int videoHeight2 = uubVar.F0.getVideoHeight();
            if (videoWidth2 > 0 && videoHeight2 > 0) {
                crb crbVar2 = uubVar.O1;
                crbVar2.k0 = videoWidth2;
                crbVar2.l0 = videoHeight2;
                crbVar2.z();
            }
        }
        uubVar.m0(true);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 18:
                j91 j91Var = (j91) obj2;
                exb exbVar = (exb) obj;
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < exbVar.a.size(); i++) {
                    dxb dxbVar = (dxb) exbVar.a.get(i);
                    bmb bmbVar = new bmb();
                    bmbVar.a = dxbVar.a;
                    bmbVar.b = dxbVar.d;
                    bmbVar.c = dxbVar.e;
                    bmbVar.d = dxbVar.b;
                    bmbVar.e = dxbVar.c;
                    arrayList.add(bmbVar);
                }
                j91Var.a(arrayList);
                break;
            default:
                cmb cmbVar = (cmb) obj2;
                List list = (List) obj;
                if (list.size() <= 0) {
                    rk4.b("objimg: no objects");
                    break;
                } else {
                    int i2 = ((sy5) list.get(0)).c;
                    String[] strArr = gif.a;
                    String str = null;
                    if (strArr == null) {
                        strArr = new String[]{"👥", "🔥", "📚", "🏔", "🧊", "🍱", null, "🚰", "🧸", "🗿", "🍔", "🚜", "🛷", "🐠", "🎪", null, "🪑", "🧔", "🌉", "🩰", "🐦", "🚣", "🏞", null, "🏭", "🎓", "🍶", "🌿", "🌸", "🛋", "😎", "🏗", "🎡", "🐠", "🤿", "🐶", "⛵", "🎨", "🏆", "🧗", "🏸", "🦁", "🚲", "🏟", null, "⛵", "🙂", "🏄", "🍟", "🌇", "🌭", "🩳", "🚌", "🐂", "🌌", "🐹", "🪨", "👥", "👗", "👣", null, "🐻", "🍽", "🗼", "🧱", "🗑", "👤", "🏄", "👙", "🎢", "🏕", "🎠", "🚽", "😆", "🎈", "🎤", "👗", "🚧", "📦", "🐠", "🧺", "🌼", "🛒", "🥊", "💍", "💎", "🎰", "🚗", "🪜", "💻", "🍳", "📽️", "🪑", "🖼", "🍷", "🚢", "🛳", "👥", "🧗", "🕳", "👔", "🛠", "🌊", "🤡", "🎉", "🚴", "☄️", "🎓", "🏟", "🎄", "⛪", "🕰", "👨", "🐄", "🌴", "🖥", "🥌", "🍲", "🐱", "🧃", "🍚", null, "👥", "🏙", null, "🧸", "🍪", "🟩", "🕎", "🧶", "🛹", "✂️", "💅", "🥤", "🍴", "📜", null, "👘", "🧸", "📱", "🚦", "❄️", "🇵🇷", "⛓", "💃", "🏜", "🎅", "🦃", "🤵", "👄", "🏜", "🦕", "👳\u200d♂️", "🔥", "🛏", "🥽", "🐉", "🛋", "🛷", "🧢", "📋", "🎩", "🍨", "🐎", "🧶", "👕", "🧣", "🏖", "⚽", "🖤", "🎧", "🏛", "🚘", "🛹", "🦢", "🍖", "🥅", "🧁", "🐕", "🚤", "🌳", "☕", "⚽", "🧸", "🍲", "🧍", "📖", "🍉", "🍜", "✨", "💼", "🌳", "🐕", "🌲", "🚩", "⛵", "🦶", "🧥", null, "🛏", null, "🛁", "🗻", "🤸\u200d♀️", "👂", "🌸", "🐚", "👵", "🏛", "👁️", "🛏", "⚖️", "🎒", "🐎", "✨", "🛸", "💇", "🧸", "👥", "🪟", "🌟", "🐱", "🐄", "🐞", "❄️", "💍", "🚪", "💎", "🧶", "🏺", "🧥", "❤️", "💪", "🏍", "💰", "🕌", "🍽", "💃", "🛶", "🏖", "🧾", "🏞", "🚨", "🐴", "🧥", "📯", "⌚", "🧱", "🤿", "👖", "🏊", "🎸", "🎭", "🤘", "🌕", "🧥", "💍", "📱", "🪖", "🍽", "🎉", "🌌", "📰", "🗞", null, "🎹", "🪴", "🛂", "🐧", "🐕", "🏰", "🏵", "🏇", "📝", "🎶", "⛵", "🍕", "🐾", "🧵", "🐦", "🛹", "🏄", "🏉", "💄", "🏞", "🏁", "🚣", "🛣", "🏃", "🛋", "🏠", "⭐", "🏅", "👟", "🚤", "🪐", "😴", "🤲", "🏊", "🏫", "🍣", "🛋", "🦸", "😎", "⛷", "🚢", "🎵", "📚", "🏙", "🌋", "📺", "🐎", "💉", "🚆", "🚪", "🥤", "🚗", "👜", "💡", "🎫", "🍷", "🍗", "🎡", "🏄", "💻", null, null, "🏡", "🎣", "❤️", "🌱", "☕", "🍞", "🏖", null, "🏛", "🚁", "⛰", "🦆", "🌱", "🐢", "🐊", "🎶", "👟", "🧶", "💍", "🎤", "🎡", "🏂", "🚤", "🧱", "🚀", "🏠", "🏖", "🌈", "🌿", "👨", "🌷", "👗", "🏞", "🐶", "🦸", "🌸", "🍽", "🔊", "⛪", "🏢", "✈️", "🐾", "🐂", "🪑", "🛕", "🦋", "👠", "🏃", "🪡", "🍳", "🏰", "🌌", "🐛", "🏎", null, "✈️", "🚣", "🧵", "🤵", "🎢", "🍲", "🥦", "🚲", "👖", "🪴", "🗄", "🎂", "💺", "✈️", null, "🌫", "🎆", "🚜", "🦭", "📚", "💇", "⚡", "🚐", "🐱", "🚗", "👖", "🌾", "🤿", "☔", "🛣", "⛵", "🐶", "🔳", "🍽", "👰", "💧", null, "🍴", "🚙", "👶", "👓", "🚗", "✈️", "✋", "🐎", "🏞", "🍽", "⚾", "🍷", "👰", "🌿", "🥧", "🎒", "🃏", "🦹", "🪖", "🛶", "🤳", "🛺", "🏚", "🏹", "🚀", null, "⛈", "⛑"};
                        gif.a = strArr;
                    }
                    if (i2 >= 0 && i2 < strArr.length) {
                        str = strArr[i2];
                    }
                    cmbVar.g0 = str;
                    StringBuilder sb = new StringBuilder("objimg: detected #");
                    sb.append(((sy5) list.get(0)).c);
                    sb.append(" ");
                    sb.append(cmbVar.g0);
                    sb.append(" ");
                    hd9.r(((sy5) list.get(0)).a, sb);
                    s24.g(cmbVar.g0);
                    break;
                }
                break;
        }
    }

    @Override // xz5
    public final void r(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override // xz5
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        int s;
        qh7 qh7Var;
        vi9 x;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                d1b d1bVar = (d1b) obj;
                ImageReceiver imageReceiver2 = d1bVar.d;
                ImageReceiver imageReceiver3 = d1bVar.c;
                if (z && !z2 && (qh7Var = d1bVar.n) != null && qh7Var.C2() && imageReceiver3.m() != null) {
                    if (imageReceiver2.m() != null) {
                        imageReceiver2.m().recycle();
                    }
                    imageReceiver2.e0(Utilities.D(imageReceiver3.m(), false));
                }
                if (z && !z2 && d1bVar.A0 && imageReceiver3.m() != null) {
                    int K0 = cn.K0(imageReceiver3.m());
                    d1bVar.a = K0;
                    CheckBoxBase checkBoxBase = d1bVar.V;
                    if (checkBoxBase != null && checkBoxBase.x != (s = d7c.s(K0, d7c.q1(0.25f, -1)))) {
                        checkBoxBase.x = s;
                        checkBoxBase.b();
                        break;
                    }
                }
                break;
            default:
                nmb nmbVar = (nmb) obj;
                if (z && !z2 && (x = imageReceiver.x()) != null) {
                    nmbVar.q(x);
                    break;
                }
                break;
        }
    }

    @Override // fg4
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        View view = ((pdb) this.b).b;
        if (view instanceof do1) {
            ((do1) view).V();
        } else {
            view.invalidate();
        }
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                ((e3b) obj).getMessagesController().P3(1);
                break;
            case 21:
                lnb lnbVar = (lnb) obj;
                lnbVar.e.presentFragment(new StickersActivity(lnbVar.d ? 1 : 0, null));
                efVar.dismiss();
                break;
            default:
                cn.x1((mnb) obj);
                efVar.dismiss();
                break;
        }
    }

    @Override // a78
    public final ipd z1(View view, ipd ipdVar) {
        nvb nvbVar = (nvb) this.b;
        x26 J0 = cn.J0(ipdVar, false);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) nvbVar.w.getLayoutParams();
        marginLayoutParams.topMargin = nvbVar.c ? 0 : ipdVar.d();
        marginLayoutParams.bottomMargin = nvbVar.c ? ipdVar.a.f(2).d : ipdVar.a();
        marginLayoutParams.leftMargin = J0.a;
        marginLayoutParams.rightMargin = J0.c;
        bvb bvbVar = nvbVar.s;
        if (bvbVar != null) {
            bvbVar.requestLayout();
        }
        cvb cvbVar = nvbVar.w;
        if (cvbVar != null) {
            cvbVar.requestLayout();
        }
        return ipd.b;
    }

    private final void o(ImageReceiver imageReceiver) {
    }

    private final void p(ImageReceiver imageReceiver) {
    }

    private final void k(int i, Drawable drawable) {
    }

    private final void n(int i, Drawable drawable) {
    }

    @Override // fg4
    public final void u0(float f, int i) {
    }

    @Override // jn9
    public final void x(View view, float f, float f2) {
    }
}
