// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.OnSuccessListener;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.camera.CameraController;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.f0;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class mpa implements xl7, xt5, o6d, rmc, n15, r03, pb4, vmc, qb8, vg0, OnSuccessListener, vd, hmb, hza, CameraController.VideoTakeCallback, vz7, ew2, Vector.TLDeserializer, fua {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mpa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // xl7
    public final void a(String str) {
        bgb storiesController;
        qsa qsaVar = ((opa) this.b).d;
        storiesController = qsaVar.getStoriesController();
        storiesController.q(qsaVar.m1, str, new hpa(qsaVar, (byte) 1));
    }

    @Override // ew2
    public final void accept(Object obj) {
        ((vu5) this.b).c((k73) obj);
    }

    @Override // n15
    public final void b(Canvas canvas) {
        lya lyaVar = (lya) this.b;
        canvas.save();
        canvas.translate(lyaVar.a.getX(), lyaVar.a.getY());
        lyaVar.a.draw(canvas);
        canvas.restore();
    }

    @Override // qb8
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                qmc qmcVar = (qmc) obj;
                if (i != 1) {
                    if (i != 3) {
                        qmcVar.a(Boolean.FALSE, null);
                        break;
                    }
                } else {
                    qmcVar.a(Boolean.TRUE, null);
                    break;
                }
                break;
            case 9:
                yz4 yz4Var = (yz4) obj;
                if (i != 1) {
                    if (i != 3) {
                        yz4Var.a(Boolean.FALSE, null);
                        break;
                    }
                } else {
                    yz4Var.a(Boolean.TRUE, null);
                    break;
                }
                break;
            default:
                xg2 xg2Var = (xg2) obj;
                if (i != 1) {
                    if (i != 3) {
                        xg2Var.a(Boolean.FALSE, null);
                        break;
                    }
                } else {
                    xg2Var.a(Boolean.TRUE, null);
                    break;
                }
                break;
        }
    }

    @Override // fua
    public final float d(RecyclerView recyclerView) {
        return hua.j(recyclerView);
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLRPC.PhotoSize lambda$readParams$0;
        TLRPC.PhotoSize lambda$readParams$02;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 25:
                lambda$readParams$0 = ((TLRPC.TL_stickerSet) obj).lambda$readParams$0(inputSerializedData, i, z);
                return lambda$readParams$0;
            default:
                lambda$readParams$02 = ((TLRPC.TL_stickerSet_layer143) obj).lambda$readParams$0(inputSerializedData, i, z);
                return lambda$readParams$02;
        }
    }

    @Override // hza
    public final void e(cza czaVar, float f, float f2) {
        chb chbVar = (chb) this.b;
        if (chbVar.v.y) {
            return;
        }
        czaVar.q = new bhb(chbVar, (byte) 2);
        float sqrt = (float) Math.sqrt(Math.pow(r0.getHeight(), 2.0d) + Math.pow(r0.getWidth(), 2.0d));
        ArrayList arrayList = chbVar.i;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((cza) obj).j(f, f2, sqrt, false);
        }
    }

    @Override // rmc
    public final Object f(Integer num, Object obj) {
        return (CharSequence) ((vb) this.b).a((Integer) obj);
    }

    @Override // hmb
    public final void g(float f, Canvas canvas, RectF rectF, boolean z) {
        Path path = (Path) this.b;
        if (z) {
            return;
        }
        path.rewind();
        float pow = (float) Math.pow(f, 2.0d);
        path.addCircle((rectF.right + bm.M(7.0f)) - (bm.M(14.0f) * pow), (rectF.bottom + bm.M(7.0f)) - (bm.M(14.0f) * pow), bm.M(11.0f), Path.Direction.CW);
        canvas.clipPath(path, Region.Op.DIFFERENCE);
    }

    @Override // fua
    public final RecyclerView h(View view) {
        ((i9b) this.b).getClass();
        return ((g9b) view).a;
    }

    @Override // o6d
    public final void i(int i, int i2) {
        mwa mwaVar = (mwa) this.b;
        mwaVar.x = i;
        mwaVar.y = i2;
        jwa jwaVar = mwaVar.M;
        if (jwaVar != null) {
            jwaVar.invalidate();
        }
    }

    @Override // vmc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        e S;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 7:
                ((d7b) obj3).S((ArrayList) obj, (Integer) obj2, (Long) number, (ArrayList) serializable, (ArrayList) serializable2);
                break;
            case 11:
                g9b g9bVar = (g9b) obj3;
                gic gicVar = (gic) obj;
                Object obj4 = gicVar.H;
                if (!(obj4 instanceof TL_stars.StarsTransaction)) {
                    if ((obj4 instanceof TL_wallet.walletTransaction) && (S = LaunchActivity.S()) != null) {
                        S.presentFragment(new i1d());
                        break;
                    }
                } else {
                    j9b.m1(g9bVar.getContext(), false, 0L, g9bVar.c, (TL_stars.StarsTransaction) gicVar.H, g9bVar.b);
                    break;
                }
                break;
            default:
                ((cpb) obj3).b0((gic) obj);
                break;
        }
    }

    @Override // r03
    public final void m(long j) {
        ((f4b) this.b).f();
    }

    @Override // vd
    public final void o(de deVar, int i) {
        int i2;
        int i3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 16:
                reb rebVar = (reb) obj;
                rebVar.e.presentFragment(new StickersActivity(rebVar.d ? 1 : 0, null));
                deVar.dismiss();
                break;
            case 17:
                bm.w1((teb) obj);
                deVar.dismiss();
                break;
            case 28:
                ThemeActivity themeActivity = ((myb) obj).a;
                boolean F0 = themeActivity.F0(bm.R1() ? 18 : 16);
                if (themeActivity.E0(17, true)) {
                    F0 = true;
                }
                if (F0) {
                    f0 f0Var = themeActivity.a;
                    i2 = themeActivity.textSizeRow;
                    f0Var.h(i2, new Object());
                    f0 f0Var2 = themeActivity.a;
                    i3 = themeActivity.bubbleRadiusRow;
                    f0Var2.h(i3, new Object());
                }
                if (themeActivity.c != null) {
                    byb O0 = cyb.O0("Blue");
                    byb A0 = cyb.A0();
                    SparseArray sparseArray = O0.b0;
                    byte b2 = cyb.n;
                    ayb aybVar = (ayb) sparseArray.get(b2);
                    if (aybVar != null) {
                        xxb xxbVar = new xxb();
                        xxbVar.c = "d";
                        xxbVar.a = "Blue_99_wp.jpg";
                        xxbVar.b = "Blue_99_wp.jpg";
                        aybVar.y = xxbVar;
                        O0.v(xxbVar);
                    }
                    if (O0 == A0) {
                        if (O0.Z == b2) {
                            cyb.s1(true);
                            break;
                        } else {
                            cyb.J1(A0, themeActivity.f == 1, b2, null);
                            themeActivity.a.g(themeActivity.v0);
                            break;
                        }
                    } else {
                        O0.u(b2);
                        cyb.x1(O0, true, false, true, false, false);
                        themeActivity.c.I1(O0, null);
                        themeActivity.c.D0(0);
                        break;
                    }
                }
                break;
            default:
                w0c w0cVar = ((a0c) obj).a;
                byb bybVar = w0cVar.g0;
                cyb.h0(bybVar, w0cVar.w, true);
                cyb.o();
                cyb.r1(false, false);
                rv7.e().k(rv7.y4, bybVar, Boolean.valueOf(w0cVar.h0), null, -1);
                w0cVar.finishFragment();
                break;
        }
    }

    @Override // org.telegram.messenger.camera.CameraController.VideoTakeCallback
    public final void onFinishVideoRecording(String str, long j) {
        ukb ukbVar = (ukb) this.b;
        ulb ulbVar = ukbVar.a;
        ve9 ve9Var = ulbVar.P0;
        int i = ulbVar.c;
        if (ve9Var != null) {
            ve9Var.g(true);
        }
        if (ulbVar.q0()) {
            ulbVar.s.d();
        }
        if (ulbVar.H1 == null || ulbVar.C0 == null) {
            return;
        }
        ulbVar.R1 = false;
        ulbVar.S1 = false;
        ud1 ud1Var = ulbVar.D0;
        if (ud1Var != null) {
            ud1Var.h(false);
        }
        if (j <= 800) {
            ulbVar.f(false, true);
            ulbVar.d0(false);
            ulbVar.K0.b(false, true);
            ve9 ve9Var2 = ulbVar.P0;
            if (ve9Var2 != null) {
                ve9Var2.g(true);
            }
            try {
                ulbVar.H1.delete();
                ulbVar.H1 = null;
            } catch (Exception e) {
                bg4.g(e, true);
            }
            if (str != null) {
                try {
                    new File(str).delete();
                    return;
                } catch (Exception e2) {
                    bg4.g(e2, true);
                    return;
                }
            }
            return;
        }
        ulbVar.i0(false, true);
        dib o = dib.o(ulbVar.H1, str, j);
        o.J0 = ulbVar.w0;
        o.K0 = ulbVar.x0;
        o.A();
        ulbVar.f(false, true);
        ulbVar.d0(false);
        ulbVar.K0.b(false, true);
        ve9 ve9Var3 = ulbVar.P0;
        if (ve9Var3 != null) {
            ve9Var3.g(true);
        }
        if (!ulbVar.B0.i()) {
            ulbVar.L1 = o;
            akb.a(i, o);
            ulbVar.M1 = false;
            int videoWidth = ulbVar.C0.getVideoWidth();
            int videoHeight = ulbVar.C0.getVideoHeight();
            if (videoWidth > 0 && videoHeight > 0) {
                dib dibVar = ulbVar.L1;
                dibVar.k0 = videoWidth;
                dibVar.l0 = videoHeight;
                dibVar.z();
            }
            ulbVar.K(new skb(ukbVar, (byte) 3), 0L);
            return;
        }
        ulbVar.H1 = null;
        o.P = 1.0f;
        if (ulbVar.B0.l(o)) {
            dib a = dib.a(ulbVar.B0.getLayout(), ulbVar.B0.getContent());
            ulbVar.L1 = a;
            akb.a(i, a);
            ulbVar.M1 = false;
            int videoWidth2 = ulbVar.C0.getVideoWidth();
            int videoHeight2 = ulbVar.C0.getVideoHeight();
            if (videoWidth2 > 0 && videoHeight2 > 0) {
                dib dibVar2 = ulbVar.L1;
                dibVar2.k0 = videoWidth2;
                dibVar2.l0 = videoHeight2;
                dibVar2.z();
            }
        }
        ulbVar.m0(true);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 13:
                u71 u71Var = (u71) obj2;
                dob dobVar = (dob) obj;
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < dobVar.a.size(); i++) {
                    cob cobVar = (cob) dobVar.a.get(i);
                    hdb hdbVar = new hdb();
                    hdbVar.a = cobVar.a;
                    hdbVar.b = cobVar.d;
                    hdbVar.c = cobVar.e;
                    hdbVar.d = cobVar.b;
                    hdbVar.e = cobVar.c;
                    arrayList.add(hdbVar);
                }
                u71Var.a(arrayList);
                break;
            default:
                idb idbVar = (idb) obj2;
                List list = (List) obj;
                if (list.size() <= 0) {
                    bg4.b("objimg: no objects");
                    break;
                } else {
                    int i2 = ((rs5) list.get(0)).c;
                    String[] strArr = c6f.a;
                    String str = null;
                    if (strArr == null) {
                        strArr = new String[]{"👥", "🔥", "📚", "🏔", "🧊", "🍱", null, "🚰", "🧸", "🗿", "🍔", "🚜", "🛷", "🐠", "🎪", null, "🪑", "🧔", "🌉", "🩰", "🐦", "🚣", "🏞", null, "🏭", "🎓", "🍶", "🌿", "🌸", "🛋", "😎", "🏗", "🎡", "🐠", "🤿", "🐶", "⛵", "🎨", "🏆", "🧗", "🏸", "🦁", "🚲", "🏟", null, "⛵", "🙂", "🏄", "🍟", "🌇", "🌭", "🩳", "🚌", "🐂", "🌌", "🐹", "🪨", "👥", "👗", "👣", null, "🐻", "🍽", "🗼", "🧱", "🗑", "👤", "🏄", "👙", "🎢", "🏕", "🎠", "🚽", "😆", "🎈", "🎤", "👗", "🚧", "📦", "🐠", "🧺", "🌼", "🛒", "🥊", "💍", "💎", "🎰", "🚗", "🪜", "💻", "🍳", "📽️", "🪑", "🖼", "🍷", "🚢", "🛳", "👥", "🧗", "🕳", "👔", "🛠", "🌊", "🤡", "🎉", "🚴", "☄️", "🎓", "🏟", "🎄", "⛪", "🕰", "👨", "🐄", "🌴", "🖥", "🥌", "🍲", "🐱", "🧃", "🍚", null, "👥", "🏙", null, "🧸", "🍪", "🟩", "🕎", "🧶", "🛹", "✂️", "💅", "🥤", "🍴", "📜", null, "👘", "🧸", "📱", "🚦", "❄️", "🇵🇷", "⛓", "💃", "🏜", "🎅", "🦃", "🤵", "👄", "🏜", "🦕", "👳\u200d♂️", "🔥", "🛏", "🥽", "🐉", "🛋", "🛷", "🧢", "📋", "🎩", "🍨", "🐎", "🧶", "👕", "🧣", "🏖", "⚽", "🖤", "🎧", "🏛", "🚘", "🛹", "🦢", "🍖", "🥅", "🧁", "🐕", "🚤", "🌳", "☕", "⚽", "🧸", "🍲", "🧍", "📖", "🍉", "🍜", "✨", "💼", "🌳", "🐕", "🌲", "🚩", "⛵", "🦶", "🧥", null, "🛏", null, "🛁", "🗻", "🤸\u200d♀️", "👂", "🌸", "🐚", "👵", "🏛", "👁️", "🛏", "⚖️", "🎒", "🐎", "✨", "🛸", "💇", "🧸", "👥", "🪟", "🌟", "🐱", "🐄", "🐞", "❄️", "💍", "🚪", "💎", "🧶", "🏺", "🧥", "❤️", "💪", "🏍", "💰", "🕌", "🍽", "💃", "🛶", "🏖", "🧾", "🏞", "🚨", "🐴", "🧥", "📯", "⌚", "🧱", "🤿", "👖", "🏊", "🎸", "🎭", "🤘", "🌕", "🧥", "💍", "📱", "🪖", "🍽", "🎉", "🌌", "📰", "🗞", null, "🎹", "🪴", "🛂", "🐧", "🐕", "🏰", "🏵", "🏇", "📝", "🎶", "⛵", "🍕", "🐾", "🧵", "🐦", "🛹", "🏄", "🏉", "💄", "🏞", "🏁", "🚣", "🛣", "🏃", "🛋", "🏠", "⭐", "🏅", "👟", "🚤", "🪐", "😴", "🤲", "🏊", "🏫", "🍣", "🛋", "🦸", "😎", "⛷", "🚢", "🎵", "📚", "🏙", "🌋", "📺", "🐎", "💉", "🚆", "🚪", "🥤", "🚗", "👜", "💡", "🎫", "🍷", "🍗", "🎡", "🏄", "💻", null, null, "🏡", "🎣", "❤️", "🌱", "☕", "🍞", "🏖", null, "🏛", "🚁", "⛰", "🦆", "🌱", "🐢", "🐊", "🎶", "👟", "🧶", "💍", "🎤", "🎡", "🏂", "🚤", "🧱", "🚀", "🏠", "🏖", "🌈", "🌿", "👨", "🌷", "👗", "🏞", "🐶", "🦸", "🌸", "🍽", "🔊", "⛪", "🏢", "✈️", "🐾", "🐂", "🪑", "🛕", "🦋", "👠", "🏃", "🪡", "🍳", "🏰", "🌌", "🐛", "🏎", null, "✈️", "🚣", "🧵", "🤵", "🎢", "🍲", "🥦", "🚲", "👖", "🪴", "🗄", "🎂", "💺", "✈️", null, "🌫", "🎆", "🚜", "🦭", "📚", "💇", "⚡", "🚐", "🐱", "🚗", "👖", "🌾", "🤿", "☔", "🛣", "⛵", "🐶", "🔳", "🍽", "👰", "💧", null, "🍴", "🚙", "👶", "👓", "🚗", "✈️", "✋", "🐎", "🏞", "🍽", "⚾", "🍷", "👰", "🌿", "🥧", "🎒", "🃏", "🦹", "🪖", "🛶", "🤳", "🛺", "🏚", "🏹", "🚀", null, "⛈", "⛑"};
                        c6f.a = strArr;
                    }
                    if (i2 >= 0 && i2 < strArr.length) {
                        str = strArr[i2];
                    }
                    idbVar.d0 = str;
                    StringBuilder sb = new StringBuilder("objimg: detected #");
                    sb.append(((rs5) list.get(0)).c);
                    sb.append(" ");
                    sb.append(idbVar.d0);
                    sb.append(" ");
                    ps9.r(((rs5) list.get(0)).a, sb);
                    qy3.g(idbVar.d0);
                    break;
                }
                break;
        }
    }

    @Override // xt5
    public final void q(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override // fua
    public final /* synthetic */ void r(RecyclerView recyclerView) {
        ps9.d(recyclerView);
    }

    @Override // vz7
    public final ndd r1(View view, ndd nddVar) {
        nmb nmbVar = (nmb) this.b;
        uw5 I0 = bm.I0(nddVar, false);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) nmbVar.w.getLayoutParams();
        marginLayoutParams.topMargin = nmbVar.c ? 0 : nddVar.d();
        marginLayoutParams.bottomMargin = nmbVar.c ? nddVar.a.f(2).d : nddVar.a();
        marginLayoutParams.leftMargin = I0.a;
        marginLayoutParams.rightMargin = I0.c;
        bmb bmbVar = nmbVar.s;
        if (bmbVar != null) {
            bmbVar.requestLayout();
        }
        cmb cmbVar = nmbVar.w;
        if (cmbVar != null) {
            cmbVar.requestLayout();
        }
        return ndd.b;
    }

    @Override // xt5
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        int s;
        ab7 ab7Var;
        db9 y;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                tsa tsaVar = (tsa) obj;
                ImageReceiver imageReceiver2 = tsaVar.d;
                ImageReceiver imageReceiver3 = tsaVar.c;
                if (z && !z2 && (ab7Var = tsaVar.n) != null && ab7Var.u2() && imageReceiver3.n() != null) {
                    if (imageReceiver2.n() != null) {
                        imageReceiver2.n().recycle();
                    }
                    imageReceiver2.f0(Utilities.D(imageReceiver3.n(), false));
                }
                if (z && !z2 && tsaVar.x0 && imageReceiver3.n() != null) {
                    int J0 = bm.J0(imageReceiver3.n());
                    tsaVar.a = J0;
                    CheckBoxBase checkBoxBase = tsaVar.Q;
                    if (checkBoxBase != null && checkBoxBase.x != (s = cyb.s(J0, cyb.p1(0.25f, -1)))) {
                        checkBoxBase.x = s;
                        checkBoxBase.b();
                        break;
                    }
                }
                break;
            default:
                tdb tdbVar = (tdb) obj;
                if (z && !z2 && (y = imageReceiver.y()) != null) {
                    tdbVar.q(y);
                    break;
                }
                break;
        }
    }

    @Override // pb4
    public final void u(int i, float f, float f2, qb4 qb4Var) {
        View view = ((u4b) this.b).b;
        if (view instanceof lm1) {
            ((lm1) view).Y();
        } else {
            view.invalidate();
        }
    }

    @Override // xt5
    public final void x(int i, Drawable drawable) {
        byte b = this.a;
    }

    private final void n(ImageReceiver imageReceiver) {
    }

    private final void p(ImageReceiver imageReceiver) {
    }

    private final void k(int i, Drawable drawable) {
    }

    private final void l(int i, Drawable drawable) {
    }

    @Override // pb4
    public final void E(float f, int i) {
    }
}
