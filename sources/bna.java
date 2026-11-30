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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class bna implements rp5, b0d, hgc, qx4, ly2, d94, lgc, g68, nf0, OnSuccessListener, fd, dgb, lta, CameraController.VideoTakeCallback, qu7, xt2, Vector.TLDeserializer, noa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bna(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // d94
    public final void B(int i, float f, float f2, e94 e94Var) {
        View view = ((uya) this.b).b;
        if (view instanceof fl1) {
            ((fl1) view).V();
        } else {
            view.invalidate();
        }
    }

    @Override // rp5
    public final void G(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override // qu7
    public final a7d O(View view, a7d a7dVar) {
        jgb jgbVar = (jgb) this.b;
        os5 I0 = hl.I0(a7dVar, false);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) jgbVar.w.getLayoutParams();
        marginLayoutParams.topMargin = jgbVar.c ? 0 : a7dVar.d();
        marginLayoutParams.bottomMargin = jgbVar.c ? a7dVar.a.f(2).d : a7dVar.a();
        marginLayoutParams.leftMargin = I0.a;
        marginLayoutParams.rightMargin = I0.c;
        xfb xfbVar = jgbVar.s;
        if (xfbVar != null) {
            xfbVar.requestLayout();
        }
        yfb yfbVar = jgbVar.w;
        if (yfbVar != null) {
            yfbVar.requestLayout();
        }
        return a7d.b;
    }

    @Override // qx4
    public final void a(Canvas canvas) {
        qsa qsaVar = (qsa) this.b;
        canvas.save();
        canvas.translate(qsaVar.a.getX(), qsaVar.a.getY());
        qsaVar.a.draw(canvas);
        canvas.restore();
    }

    @Override // xt2
    public final void accept(Object obj) {
        ((pq5) this.b).c((a53) obj);
    }

    @Override // noa
    public final float b(RecyclerView recyclerView) {
        return poa.j(recyclerView);
    }

    @Override // g68
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                ggc ggcVar = (ggc) obj;
                if (i != 1) {
                    if (i != 3) {
                        ggcVar.a(Boolean.FALSE, null);
                        break;
                    }
                } else {
                    ggcVar.a(Boolean.TRUE, null);
                    break;
                }
                break;
            case 8:
                ax4 ax4Var = (ax4) obj;
                if (i != 1) {
                    if (i != 3) {
                        ax4Var.a(Boolean.FALSE, null);
                        break;
                    }
                } else {
                    ax4Var.a(Boolean.TRUE, null);
                    break;
                }
                break;
            default:
                af2 af2Var = (af2) obj;
                if (i != 1) {
                    if (i != 3) {
                        af2Var.a(Boolean.FALSE, null);
                        break;
                    }
                } else {
                    af2Var.a(Boolean.TRUE, null);
                    break;
                }
                break;
        }
    }

    @Override // b0d
    public final void d(int i, int i2) {
        rqa rqaVar = (rqa) this.b;
        rqaVar.x = i;
        rqaVar.y = i2;
        eu8 eu8Var = rqaVar.M;
        if (eu8Var != null) {
            eu8Var.invalidate();
        }
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLRPC.PhotoSize lambda$readParams$0;
        TLRPC.PhotoSize lambda$readParams$02;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 24:
                lambda$readParams$0 = ((TLRPC.TL_stickerSet) obj).lambda$readParams$0(inputSerializedData, i, z);
                return lambda$readParams$0;
            default:
                lambda$readParams$02 = ((TLRPC.TL_stickerSet_layer143) obj).lambda$readParams$0(inputSerializedData, i, z);
                return lambda$readParams$02;
        }
    }

    @Override // lta
    public final void e(hta htaVar, float f, float f2) {
        abb abbVar = (abb) this.b;
        if (abbVar.v.y) {
            return;
        }
        htaVar.q = new zab(abbVar, (byte) 2);
        float sqrt = (float) Math.sqrt(Math.pow(r0.getHeight(), 2.0d) + Math.pow(r0.getWidth(), 2.0d));
        ArrayList arrayList = abbVar.i;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((hta) obj).k(f, f2, sqrt, false);
        }
    }

    @Override // lgc
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        e S;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 6:
                ((e1b) obj3).S((ArrayList) obj, (Integer) obj2, (Long) number, (ArrayList) serializable, (ArrayList) serializable2);
                break;
            case 10:
                e3b e3bVar = (e3b) obj3;
                acc accVar = (acc) obj;
                Object obj4 = accVar.H;
                if (!(obj4 instanceof TL_stars.StarsTransaction)) {
                    if ((obj4 instanceof TL_wallet.walletTransaction) && (S = LaunchActivity.S()) != null) {
                        S.presentFragment(new zuc());
                        break;
                    }
                } else {
                    h3b.k1(e3bVar.getContext(), false, 0L, e3bVar.c, (TL_stars.StarsTransaction) accVar.H, e3bVar.b);
                    break;
                }
                break;
            case 23:
                ((yib) obj3).Z((acc) obj);
                break;
            default:
                ((swb) obj3).Z((acc) obj, (View) obj2);
                break;
        }
    }

    @Override // hgc
    public final Object g(Integer num, Object obj) {
        return (CharSequence) ((sb) this.b).a((Integer) obj);
    }

    @Override // dgb
    public final void h(float f, Canvas canvas, RectF rectF, boolean z) {
        Path path = (Path) this.b;
        if (z) {
            return;
        }
        path.rewind();
        float pow = (float) Math.pow(f, 2.0d);
        path.addCircle((rectF.right + hl.M(7.0f)) - (hl.M(14.0f) * pow), (rectF.bottom + hl.M(7.0f)) - (hl.M(14.0f) * pow), hl.M(11.0f), Path.Direction.CW);
        canvas.clipPath(path, Region.Op.DIFFERENCE);
    }

    @Override // noa
    public final RecyclerView i(View view) {
        ((g3b) this.b).getClass();
        return ((e3b) view).a;
    }

    @Override // ly2
    public final void o(long j) {
        ((gya) this.b).f();
    }

    @Override // org.telegram.messenger.camera.CameraController.VideoTakeCallback
    public final void onFinishVideoRecording(String str, long j) {
        qeb qebVar = (qeb) this.b;
        qfb qfbVar = qebVar.a;
        i99 i99Var = qfbVar.P0;
        int i = qfbVar.c;
        if (i99Var != null) {
            i99Var.g(true);
        }
        if (qfbVar.q0()) {
            qfbVar.s.d();
        }
        if (qfbVar.H1 == null || qfbVar.C0 == null) {
            return;
        }
        qfbVar.R1 = false;
        qfbVar.S1 = false;
        jc1 jc1Var = qfbVar.D0;
        if (jc1Var != null) {
            jc1Var.g(false);
        }
        if (j <= 800) {
            qfbVar.f(false, true);
            qfbVar.d0(false);
            qfbVar.K0.b(false, true);
            i99 i99Var2 = qfbVar.P0;
            if (i99Var2 != null) {
                i99Var2.g(true);
            }
            try {
                qfbVar.H1.delete();
                qfbVar.H1 = null;
            } catch (Exception e) {
                ed4.g(e, true);
            }
            if (str != null) {
                try {
                    new File(str).delete();
                    return;
                } catch (Exception e2) {
                    ed4.g(e2, true);
                    return;
                }
            }
            return;
        }
        qfbVar.i0(false, true);
        zbb o = zbb.o(qfbVar.H1, str, j);
        o.J0 = qfbVar.w0;
        o.K0 = qfbVar.x0;
        o.A();
        qfbVar.f(false, true);
        qfbVar.d0(false);
        qfbVar.K0.b(false, true);
        i99 i99Var3 = qfbVar.P0;
        if (i99Var3 != null) {
            i99Var3.g(true);
        }
        if (!qfbVar.B0.i()) {
            qfbVar.L1 = o;
            wdb.a(i, o);
            qfbVar.M1 = false;
            int videoWidth = qfbVar.C0.getVideoWidth();
            int videoHeight = qfbVar.C0.getVideoHeight();
            if (videoWidth > 0 && videoHeight > 0) {
                zbb zbbVar = qfbVar.L1;
                zbbVar.k0 = videoWidth;
                zbbVar.l0 = videoHeight;
                zbbVar.z();
            }
            qfbVar.K(new oeb(qebVar, (byte) 3), 0L);
            return;
        }
        qfbVar.H1 = null;
        o.P = 1.0f;
        if (qfbVar.B0.l(o)) {
            zbb a = zbb.a(qfbVar.B0.getLayout(), qfbVar.B0.getContent());
            qfbVar.L1 = a;
            wdb.a(i, a);
            qfbVar.M1 = false;
            int videoWidth2 = qfbVar.C0.getVideoWidth();
            int videoHeight2 = qfbVar.C0.getVideoHeight();
            if (videoWidth2 > 0 && videoHeight2 > 0) {
                zbb zbbVar2 = qfbVar.L1;
                zbbVar2.k0 = videoWidth2;
                zbbVar2.l0 = videoHeight2;
                zbbVar2.z();
            }
        }
        qfbVar.m0(true);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 12:
                j61 j61Var = (j61) obj2;
                zhb zhbVar = (zhb) obj;
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < zhbVar.a.size(); i++) {
                    yhb yhbVar = (yhb) zhbVar.a.get(i);
                    f7b f7bVar = new f7b();
                    f7bVar.a = yhbVar.a;
                    f7bVar.b = yhbVar.d;
                    f7bVar.c = yhbVar.e;
                    f7bVar.d = yhbVar.b;
                    f7bVar.e = yhbVar.c;
                    arrayList.add(f7bVar);
                }
                j61Var.a(arrayList);
                break;
            default:
                g7b g7bVar = (g7b) obj2;
                List list = (List) obj;
                if (list.size() <= 0) {
                    ed4.b("objimg: no objects");
                    break;
                } else {
                    int i2 = ((lo5) list.get(0)).c;
                    String[] strArr = lze.a;
                    String str = null;
                    if (strArr == null) {
                        strArr = new String[]{"👥", "🔥", "📚", "🏔", "🧊", "🍱", null, "🚰", "🧸", "🗿", "🍔", "🚜", "🛷", "🐠", "🎪", null, "🪑", "🧔", "🌉", "🩰", "🐦", "🚣", "🏞", null, "🏭", "🎓", "🍶", "🌿", "🌸", "🛋", "😎", "🏗", "🎡", "🐠", "🤿", "🐶", "⛵", "🎨", "🏆", "🧗", "🏸", "🦁", "🚲", "🏟", null, "⛵", "🙂", "🏄", "🍟", "🌇", "🌭", "🩳", "🚌", "🐂", "🌌", "🐹", "🪨", "👥", "👗", "👣", null, "🐻", "🍽", "🗼", "🧱", "🗑", "👤", "🏄", "👙", "🎢", "🏕", "🎠", "🚽", "😆", "🎈", "🎤", "👗", "🚧", "📦", "🐠", "🧺", "🌼", "🛒", "🥊", "💍", "💎", "🎰", "🚗", "🪜", "💻", "🍳", "📽️", "🪑", "🖼", "🍷", "🚢", "🛳", "👥", "🧗", "🕳", "👔", "🛠", "🌊", "🤡", "🎉", "🚴", "☄️", "🎓", "🏟", "🎄", "⛪", "🕰", "👨", "🐄", "🌴", "🖥", "🥌", "🍲", "🐱", "🧃", "🍚", null, "👥", "🏙", null, "🧸", "🍪", "🟩", "🕎", "🧶", "🛹", "✂️", "💅", "🥤", "🍴", "📜", null, "👘", "🧸", "📱", "🚦", "❄️", "🇵🇷", "⛓", "💃", "🏜", "🎅", "🦃", "🤵", "👄", "🏜", "🦕", "👳\u200d♂️", "🔥", "🛏", "🥽", "🐉", "🛋", "🛷", "🧢", "📋", "🎩", "🍨", "🐎", "🧶", "👕", "🧣", "🏖", "⚽", "🖤", "🎧", "🏛", "🚘", "🛹", "🦢", "🍖", "🥅", "🧁", "🐕", "🚤", "🌳", "☕", "⚽", "🧸", "🍲", "🧍", "📖", "🍉", "🍜", "✨", "💼", "🌳", "🐕", "🌲", "🚩", "⛵", "🦶", "🧥", null, "🛏", null, "🛁", "🗻", "🤸\u200d♀️", "👂", "🌸", "🐚", "👵", "🏛", "👁️", "🛏", "⚖️", "🎒", "🐎", "✨", "🛸", "💇", "🧸", "👥", "🪟", "🌟", "🐱", "🐄", "🐞", "❄️", "💍", "🚪", "💎", "🧶", "🏺", "🧥", "❤️", "💪", "🏍", "💰", "🕌", "🍽", "💃", "🛶", "🏖", "🧾", "🏞", "🚨", "🐴", "🧥", "📯", "⌚", "🧱", "🤿", "👖", "🏊", "🎸", "🎭", "🤘", "🌕", "🧥", "💍", "📱", "🪖", "🍽", "🎉", "🌌", "📰", "🗞", null, "🎹", "🪴", "🛂", "🐧", "🐕", "🏰", "🏵", "🏇", "📝", "🎶", "⛵", "🍕", "🐾", "🧵", "🐦", "🛹", "🏄", "🏉", "💄", "🏞", "🏁", "🚣", "🛣", "🏃", "🛋", "🏠", "⭐", "🏅", "👟", "🚤", "🪐", "😴", "🤲", "🏊", "🏫", "🍣", "🛋", "🦸", "😎", "⛷", "🚢", "🎵", "📚", "🏙", "🌋", "📺", "🐎", "💉", "🚆", "🚪", "🥤", "🚗", "👜", "💡", "🎫", "🍷", "🍗", "🎡", "🏄", "💻", null, null, "🏡", "🎣", "❤️", "🌱", "☕", "🍞", "🏖", null, "🏛", "🚁", "⛰", "🦆", "🌱", "🐢", "🐊", "🎶", "👟", "🧶", "💍", "🎤", "🎡", "🏂", "🚤", "🧱", "🚀", "🏠", "🏖", "🌈", "🌿", "👨", "🌷", "👗", "🏞", "🐶", "🦸", "🌸", "🍽", "🔊", "⛪", "🏢", "✈️", "🐾", "🐂", "🪑", "🛕", "🦋", "👠", "🏃", "🪡", "🍳", "🏰", "🌌", "🐛", "🏎", null, "✈️", "🚣", "🧵", "🤵", "🎢", "🍲", "🥦", "🚲", "👖", "🪴", "🗄", "🎂", "💺", "✈️", null, "🌫", "🎆", "🚜", "🦭", "📚", "💇", "⚡", "🚐", "🐱", "🚗", "👖", "🌾", "🤿", "☔", "🛣", "⛵", "🐶", "🔳", "🍽", "👰", "💧", null, "🍴", "🚙", "👶", "👓", "🚗", "✈️", "✋", "🐎", "🏞", "🍽", "⚾", "🍷", "👰", "🌿", "🥧", "🎒", "🃏", "🦹", "🪖", "🛶", "🤳", "🛺", "🏚", "🏹", "🚀", null, "⛈", "⛑"};
                        lze.a = strArr;
                    }
                    if (i2 >= 0 && i2 < strArr.length) {
                        str = strArr[i2];
                    }
                    g7bVar.d0 = str;
                    StringBuilder sb = new StringBuilder("objimg: detected #");
                    sb.append(((lo5) list.get(0)).c);
                    sb.append(" ");
                    sb.append(g7bVar.d0);
                    sb.append(" ");
                    jl9.r(((lo5) list.get(0)).a, sb);
                    bw3.g(g7bVar.d0);
                    break;
                }
                break;
        }
    }

    @Override // noa
    public final /* synthetic */ void q(RecyclerView recyclerView) {
        jl9.d(recyclerView);
    }

    @Override // rp5
    public final void t(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override // fd
    public final void u(id idVar, int i) {
        int i2;
        int i3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 15:
                r8b r8bVar = (r8b) obj;
                r8bVar.e.presentFragment(new StickersActivity(r8bVar.d ? 1 : 0, null));
                idVar.dismiss();
                break;
            case 16:
                hl.u1((s8b) obj);
                idVar.dismiss();
                break;
            case 27:
                ThemeActivity themeActivity = ((hsb) obj).a;
                boolean C0 = themeActivity.C0(hl.P1() ? 18 : 16);
                if (themeActivity.B0(17, true)) {
                    C0 = true;
                }
                if (C0) {
                    f0 f0Var = themeActivity.a;
                    i2 = themeActivity.textSizeRow;
                    f0Var.h(i2, new Object());
                    f0 f0Var2 = themeActivity.a;
                    i3 = themeActivity.bubbleRadiusRow;
                    f0Var2.h(i3, new Object());
                }
                if (themeActivity.c != null) {
                    wrb O0 = xrb.O0("Blue");
                    wrb B0 = xrb.B0();
                    SparseArray sparseArray = O0.b0;
                    byte b2 = xrb.n;
                    vrb vrbVar = (vrb) sparseArray.get(b2);
                    if (vrbVar != null) {
                        srb srbVar = new srb();
                        srbVar.c = "d";
                        srbVar.a = "Blue_99_wp.jpg";
                        srbVar.b = "Blue_99_wp.jpg";
                        vrbVar.y = srbVar;
                        O0.v(srbVar);
                    }
                    if (O0 == B0) {
                        if (O0.Z == b2) {
                            xrb.s1(true);
                            break;
                        } else {
                            xrb.I1(B0, themeActivity.f == 1, b2, null);
                            themeActivity.a.g(themeActivity.r0);
                            break;
                        }
                    } else {
                        O0.u(b2);
                        xrb.x1(O0, true, false, true, false, false);
                        themeActivity.c.E1(O0, null);
                        themeActivity.c.B0(0);
                        break;
                    }
                }
                break;
            default:
                nub nubVar = ((rtb) obj).a;
                wrb wrbVar = nubVar.g0;
                xrb.j0(wrbVar, nubVar.w, true);
                xrb.o();
                xrb.r1(false, false);
                lq7.e().k(lq7.w4, wrbVar, Boolean.valueOf(nubVar.h0), null, -1);
                nubVar.finishFragment();
                break;
        }
    }

    @Override // rp5
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        int v;
        a77 a77Var;
        p59 y;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                cna cnaVar = (cna) obj;
                ImageReceiver imageReceiver2 = cnaVar.d;
                ImageReceiver imageReceiver3 = cnaVar.c;
                if (z && !z2 && (a77Var = cnaVar.n) != null && a77Var.t2() && imageReceiver3.n() != null) {
                    if (imageReceiver2.n() != null) {
                        imageReceiver2.n().recycle();
                    }
                    imageReceiver2.f0(Utilities.D(imageReceiver3.n(), false));
                }
                if (z && !z2 && cnaVar.x0 && imageReceiver3.n() != null) {
                    int J0 = hl.J0(imageReceiver3.n());
                    cnaVar.a = J0;
                    CheckBoxBase checkBoxBase = cnaVar.Q;
                    if (checkBoxBase != null && checkBoxBase.x != (v = xrb.v(J0, xrb.p1(0.25f, -1)))) {
                        checkBoxBase.x = v;
                        checkBoxBase.b();
                        break;
                    }
                }
                break;
            default:
                r7b r7bVar = (r7b) obj;
                if (z && !z2 && (y = imageReceiver.y()) != null) {
                    r7bVar.q(y);
                    break;
                }
                break;
        }
    }

    private final void l(ImageReceiver imageReceiver) {
    }

    private final void m(ImageReceiver imageReceiver) {
    }

    private final void j(int i, Drawable drawable) {
    }

    private final void k(int i, Drawable drawable) {
    }

    @Override // d94
    public final void X(float f, int i) {
    }
}
