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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class jpa implements ul7, vt5, e6d, kmc, l15, r03, nb4, omc, nb8, vg0, OnSuccessListener, vd, amb, eza, CameraController.VideoTakeCallback, sz7, ew2, Vector.TLDeserializer, cua {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jpa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ul7
    public final void a(String str) {
        yfb storiesController;
        nsa nsaVar = ((lpa) this.b).d;
        storiesController = nsaVar.getStoriesController();
        storiesController.q(nsaVar.m1, str, new epa(nsaVar, (byte) 1));
    }

    @Override // ew2
    public final void accept(Object obj) {
        ((tu5) this.b).c((k73) obj);
    }

    @Override // l15
    public final void b(Canvas canvas) {
        iya iyaVar = (iya) this.b;
        canvas.save();
        canvas.translate(iyaVar.a.getX(), iyaVar.a.getY());
        iyaVar.a.draw(canvas);
        canvas.restore();
    }

    @Override // nb8
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                jmc jmcVar = (jmc) obj;
                if (i != 1) {
                    if (i != 3) {
                        jmcVar.a(Boolean.FALSE, null);
                        break;
                    }
                } else {
                    jmcVar.a(Boolean.TRUE, null);
                    break;
                }
                break;
            case 9:
                wz4 wz4Var = (wz4) obj;
                if (i != 1) {
                    if (i != 3) {
                        wz4Var.a(Boolean.FALSE, null);
                        break;
                    }
                } else {
                    wz4Var.a(Boolean.TRUE, null);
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

    @Override // cua
    public final float d(RecyclerView recyclerView) {
        return eua.j(recyclerView);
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

    @Override // eza
    public final void e(zya zyaVar, float f, float f2) {
        zgb zgbVar = (zgb) this.b;
        if (zgbVar.v.y) {
            return;
        }
        zyaVar.q = new ygb(zgbVar, (byte) 2);
        float sqrt = (float) Math.sqrt(Math.pow(r0.getHeight(), 2.0d) + Math.pow(r0.getWidth(), 2.0d));
        ArrayList arrayList = zgbVar.i;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((zya) obj).j(f, f2, sqrt, false);
        }
    }

    @Override // kmc
    public final Object f(Integer num, Object obj) {
        return (CharSequence) ((vb) this.b).a((Integer) obj);
    }

    @Override // amb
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

    @Override // cua
    public final RecyclerView h(View view) {
        ((f9b) this.b).getClass();
        return ((d9b) view).a;
    }

    @Override // e6d
    public final void i(int i, int i2) {
        jwa jwaVar = (jwa) this.b;
        jwaVar.x = i;
        jwaVar.y = i2;
        gwa gwaVar = jwaVar.M;
        if (gwaVar != null) {
            gwaVar.invalidate();
        }
    }

    @Override // omc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        e S;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 7:
                ((a7b) obj3).S((ArrayList) obj, (Integer) obj2, (Long) number, (ArrayList) serializable, (ArrayList) serializable2);
                break;
            case 11:
                d9b d9bVar = (d9b) obj3;
                zhc zhcVar = (zhc) obj;
                Object obj4 = zhcVar.H;
                if (!(obj4 instanceof TL_stars.StarsTransaction)) {
                    if ((obj4 instanceof TL_wallet.walletTransaction) && (S = LaunchActivity.S()) != null) {
                        S.presentFragment(new z0d());
                        break;
                    }
                } else {
                    g9b.m1(d9bVar.getContext(), false, 0L, d9bVar.c, (TL_stars.StarsTransaction) zhcVar.H, d9bVar.b);
                    break;
                }
                break;
            default:
                ((vob) obj3).b0((zhc) obj);
                break;
        }
    }

    @Override // r03
    public final void m(long j) {
        ((c4b) this.b).f();
    }

    @Override // vd
    public final void o(de deVar, int i) {
        int i2;
        int i3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 16:
                oeb oebVar = (oeb) obj;
                oebVar.e.presentFragment(new StickersActivity(oebVar.d ? 1 : 0, null));
                deVar.dismiss();
                break;
            case 17:
                bm.w1((peb) obj);
                deVar.dismiss();
                break;
            case 28:
                ThemeActivity themeActivity = ((fyb) obj).a;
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
                    uxb O0 = vxb.O0("Blue");
                    uxb A0 = vxb.A0();
                    SparseArray sparseArray = O0.b0;
                    byte b2 = vxb.n;
                    txb txbVar = (txb) sparseArray.get(b2);
                    if (txbVar != null) {
                        qxb qxbVar = new qxb();
                        qxbVar.c = "d";
                        qxbVar.a = "Blue_99_wp.jpg";
                        qxbVar.b = "Blue_99_wp.jpg";
                        txbVar.y = qxbVar;
                        O0.v(qxbVar);
                    }
                    if (O0 == A0) {
                        if (O0.Z == b2) {
                            vxb.s1(true);
                            break;
                        } else {
                            vxb.J1(A0, themeActivity.f == 1, b2, null);
                            themeActivity.a.g(themeActivity.v0);
                            break;
                        }
                    } else {
                        O0.u(b2);
                        vxb.x1(O0, true, false, true, false, false);
                        themeActivity.c.I1(O0, null);
                        themeActivity.c.D0(0);
                        break;
                    }
                }
                break;
            default:
                p0c p0cVar = ((tzb) obj).a;
                uxb uxbVar = p0cVar.g0;
                vxb.h0(uxbVar, p0cVar.w, true);
                vxb.o();
                vxb.r1(false, false);
                ov7.e().k(ov7.y4, uxbVar, Boolean.valueOf(p0cVar.h0), null, -1);
                p0cVar.finishFragment();
                break;
        }
    }

    @Override // org.telegram.messenger.camera.CameraController.VideoTakeCallback
    public final void onFinishVideoRecording(String str, long j) {
        nkb nkbVar = (nkb) this.b;
        nlb nlbVar = nkbVar.a;
        se9 se9Var = nlbVar.P0;
        int i = nlbVar.c;
        if (se9Var != null) {
            se9Var.g(true);
        }
        if (nlbVar.q0()) {
            nlbVar.s.d();
        }
        if (nlbVar.H1 == null || nlbVar.C0 == null) {
            return;
        }
        nlbVar.R1 = false;
        nlbVar.S1 = false;
        ud1 ud1Var = nlbVar.D0;
        if (ud1Var != null) {
            ud1Var.h(false);
        }
        if (j <= 800) {
            nlbVar.f(false, true);
            nlbVar.d0(false);
            nlbVar.K0.b(false, true);
            se9 se9Var2 = nlbVar.P0;
            if (se9Var2 != null) {
                se9Var2.g(true);
            }
            try {
                nlbVar.H1.delete();
                nlbVar.H1 = null;
            } catch (Exception e) {
                zf4.g(e, true);
            }
            if (str != null) {
                try {
                    new File(str).delete();
                    return;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return;
                }
            }
            return;
        }
        nlbVar.i0(false, true);
        whb o = whb.o(nlbVar.H1, str, j);
        o.J0 = nlbVar.w0;
        o.K0 = nlbVar.x0;
        o.A();
        nlbVar.f(false, true);
        nlbVar.d0(false);
        nlbVar.K0.b(false, true);
        se9 se9Var3 = nlbVar.P0;
        if (se9Var3 != null) {
            se9Var3.g(true);
        }
        if (!nlbVar.B0.i()) {
            nlbVar.L1 = o;
            tjb.a(i, o);
            nlbVar.M1 = false;
            int videoWidth = nlbVar.C0.getVideoWidth();
            int videoHeight = nlbVar.C0.getVideoHeight();
            if (videoWidth > 0 && videoHeight > 0) {
                whb whbVar = nlbVar.L1;
                whbVar.k0 = videoWidth;
                whbVar.l0 = videoHeight;
                whbVar.z();
            }
            nlbVar.K(new lkb(nkbVar, (byte) 3), 0L);
            return;
        }
        nlbVar.H1 = null;
        o.P = 1.0f;
        if (nlbVar.B0.l(o)) {
            whb a = whb.a(nlbVar.B0.getLayout(), nlbVar.B0.getContent());
            nlbVar.L1 = a;
            tjb.a(i, a);
            nlbVar.M1 = false;
            int videoWidth2 = nlbVar.C0.getVideoWidth();
            int videoHeight2 = nlbVar.C0.getVideoHeight();
            if (videoWidth2 > 0 && videoHeight2 > 0) {
                whb whbVar2 = nlbVar.L1;
                whbVar2.k0 = videoWidth2;
                whbVar2.l0 = videoHeight2;
                whbVar2.z();
            }
        }
        nlbVar.m0(true);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 13:
                u71 u71Var = (u71) obj2;
                wnb wnbVar = (wnb) obj;
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < wnbVar.a.size(); i++) {
                    vnb vnbVar = (vnb) wnbVar.a.get(i);
                    edb edbVar = new edb();
                    edbVar.a = vnbVar.a;
                    edbVar.b = vnbVar.d;
                    edbVar.c = vnbVar.e;
                    edbVar.d = vnbVar.b;
                    edbVar.e = vnbVar.c;
                    arrayList.add(edbVar);
                }
                u71Var.a(arrayList);
                break;
            default:
                fdb fdbVar = (fdb) obj2;
                List list = (List) obj;
                if (list.size() <= 0) {
                    zf4.b("objimg: no objects");
                    break;
                } else {
                    int i2 = ((ps5) list.get(0)).c;
                    String[] strArr = s5f.a;
                    String str = null;
                    if (strArr == null) {
                        strArr = new String[]{"👥", "🔥", "📚", "🏔", "🧊", "🍱", null, "🚰", "🧸", "🗿", "🍔", "🚜", "🛷", "🐠", "🎪", null, "🪑", "🧔", "🌉", "🩰", "🐦", "🚣", "🏞", null, "🏭", "🎓", "🍶", "🌿", "🌸", "🛋", "😎", "🏗", "🎡", "🐠", "🤿", "🐶", "⛵", "🎨", "🏆", "🧗", "🏸", "🦁", "🚲", "🏟", null, "⛵", "🙂", "🏄", "🍟", "🌇", "🌭", "🩳", "🚌", "🐂", "🌌", "🐹", "🪨", "👥", "👗", "👣", null, "🐻", "🍽", "🗼", "🧱", "🗑", "👤", "🏄", "👙", "🎢", "🏕", "🎠", "🚽", "😆", "🎈", "🎤", "👗", "🚧", "📦", "🐠", "🧺", "🌼", "🛒", "🥊", "💍", "💎", "🎰", "🚗", "🪜", "💻", "🍳", "📽️", "🪑", "🖼", "🍷", "🚢", "🛳", "👥", "🧗", "🕳", "👔", "🛠", "🌊", "🤡", "🎉", "🚴", "☄️", "🎓", "🏟", "🎄", "⛪", "🕰", "👨", "🐄", "🌴", "🖥", "🥌", "🍲", "🐱", "🧃", "🍚", null, "👥", "🏙", null, "🧸", "🍪", "🟩", "🕎", "🧶", "🛹", "✂️", "💅", "🥤", "🍴", "📜", null, "👘", "🧸", "📱", "🚦", "❄️", "🇵🇷", "⛓", "💃", "🏜", "🎅", "🦃", "🤵", "👄", "🏜", "🦕", "👳\u200d♂️", "🔥", "🛏", "🥽", "🐉", "🛋", "🛷", "🧢", "📋", "🎩", "🍨", "🐎", "🧶", "👕", "🧣", "🏖", "⚽", "🖤", "🎧", "🏛", "🚘", "🛹", "🦢", "🍖", "🥅", "🧁", "🐕", "🚤", "🌳", "☕", "⚽", "🧸", "🍲", "🧍", "📖", "🍉", "🍜", "✨", "💼", "🌳", "🐕", "🌲", "🚩", "⛵", "🦶", "🧥", null, "🛏", null, "🛁", "🗻", "🤸\u200d♀️", "👂", "🌸", "🐚", "👵", "🏛", "👁️", "🛏", "⚖️", "🎒", "🐎", "✨", "🛸", "💇", "🧸", "👥", "🪟", "🌟", "🐱", "🐄", "🐞", "❄️", "💍", "🚪", "💎", "🧶", "🏺", "🧥", "❤️", "💪", "🏍", "💰", "🕌", "🍽", "💃", "🛶", "🏖", "🧾", "🏞", "🚨", "🐴", "🧥", "📯", "⌚", "🧱", "🤿", "👖", "🏊", "🎸", "🎭", "🤘", "🌕", "🧥", "💍", "📱", "🪖", "🍽", "🎉", "🌌", "📰", "🗞", null, "🎹", "🪴", "🛂", "🐧", "🐕", "🏰", "🏵", "🏇", "📝", "🎶", "⛵", "🍕", "🐾", "🧵", "🐦", "🛹", "🏄", "🏉", "💄", "🏞", "🏁", "🚣", "🛣", "🏃", "🛋", "🏠", "⭐", "🏅", "👟", "🚤", "🪐", "😴", "🤲", "🏊", "🏫", "🍣", "🛋", "🦸", "😎", "⛷", "🚢", "🎵", "📚", "🏙", "🌋", "📺", "🐎", "💉", "🚆", "🚪", "🥤", "🚗", "👜", "💡", "🎫", "🍷", "🍗", "🎡", "🏄", "💻", null, null, "🏡", "🎣", "❤️", "🌱", "☕", "🍞", "🏖", null, "🏛", "🚁", "⛰", "🦆", "🌱", "🐢", "🐊", "🎶", "👟", "🧶", "💍", "🎤", "🎡", "🏂", "🚤", "🧱", "🚀", "🏠", "🏖", "🌈", "🌿", "👨", "🌷", "👗", "🏞", "🐶", "🦸", "🌸", "🍽", "🔊", "⛪", "🏢", "✈️", "🐾", "🐂", "🪑", "🛕", "🦋", "👠", "🏃", "🪡", "🍳", "🏰", "🌌", "🐛", "🏎", null, "✈️", "🚣", "🧵", "🤵", "🎢", "🍲", "🥦", "🚲", "👖", "🪴", "🗄", "🎂", "💺", "✈️", null, "🌫", "🎆", "🚜", "🦭", "📚", "💇", "⚡", "🚐", "🐱", "🚗", "👖", "🌾", "🤿", "☔", "🛣", "⛵", "🐶", "🔳", "🍽", "👰", "💧", null, "🍴", "🚙", "👶", "👓", "🚗", "✈️", "✋", "🐎", "🏞", "🍽", "⚾", "🍷", "👰", "🌿", "🥧", "🎒", "🃏", "🦹", "🪖", "🛶", "🤳", "🛺", "🏚", "🏹", "🚀", null, "⛈", "⛑"};
                        s5f.a = strArr;
                    }
                    if (i2 >= 0 && i2 < strArr.length) {
                        str = strArr[i2];
                    }
                    fdbVar.d0 = str;
                    StringBuilder sb = new StringBuilder("objimg: detected #");
                    sb.append(((ps5) list.get(0)).c);
                    sb.append(" ");
                    sb.append(fdbVar.d0);
                    sb.append(" ");
                    ms9.r(((ps5) list.get(0)).a, sb);
                    oy3.g(fdbVar.d0);
                    break;
                }
                break;
        }
    }

    @Override // vt5
    public final void q(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override // cua
    public final /* synthetic */ void r(RecyclerView recyclerView) {
        ms9.d(recyclerView);
    }

    @Override // sz7
    public final edd r1(View view, edd eddVar) {
        gmb gmbVar = (gmb) this.b;
        sw5 I0 = bm.I0(eddVar, false);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) gmbVar.w.getLayoutParams();
        marginLayoutParams.topMargin = gmbVar.c ? 0 : eddVar.d();
        marginLayoutParams.bottomMargin = gmbVar.c ? eddVar.a.f(2).d : eddVar.a();
        marginLayoutParams.leftMargin = I0.a;
        marginLayoutParams.rightMargin = I0.c;
        ulb ulbVar = gmbVar.s;
        if (ulbVar != null) {
            ulbVar.requestLayout();
        }
        vlb vlbVar = gmbVar.w;
        if (vlbVar != null) {
            vlbVar.requestLayout();
        }
        return edd.b;
    }

    @Override // vt5
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        int s;
        xa7 xa7Var;
        ab9 y;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                qsa qsaVar = (qsa) obj;
                ImageReceiver imageReceiver2 = qsaVar.d;
                ImageReceiver imageReceiver3 = qsaVar.c;
                if (z && !z2 && (xa7Var = qsaVar.n) != null && xa7Var.u2() && imageReceiver3.n() != null) {
                    if (imageReceiver2.n() != null) {
                        imageReceiver2.n().recycle();
                    }
                    imageReceiver2.f0(Utilities.D(imageReceiver3.n(), false));
                }
                if (z && !z2 && qsaVar.x0 && imageReceiver3.n() != null) {
                    int J0 = bm.J0(imageReceiver3.n());
                    qsaVar.a = J0;
                    CheckBoxBase checkBoxBase = qsaVar.Q;
                    if (checkBoxBase != null && checkBoxBase.x != (s = vxb.s(J0, vxb.p1(0.25f, -1)))) {
                        checkBoxBase.x = s;
                        checkBoxBase.b();
                        break;
                    }
                }
                break;
            default:
                qdb qdbVar = (qdb) obj;
                if (z && !z2 && (y = imageReceiver.y()) != null) {
                    qdbVar.q(y);
                    break;
                }
                break;
        }
    }

    @Override // nb4
    public final void w(int i, float f, float f2, ob4 ob4Var) {
        View view = ((r4b) this.b).b;
        if (view instanceof lm1) {
            ((lm1) view).Y();
        } else {
            view.invalidate();
        }
    }

    @Override // vt5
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

    @Override // nb4
    public final void F(float f, int i) {
    }
}
