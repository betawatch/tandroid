// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class eha implements xh2, h9b, lh7, jp5, tyc, lfc, qx4, gz2, v94, pfc, i58, ng0, OnSuccessListener, fe, ffb, msa, CameraController.VideoTakeCallback, st7, tu2, Vector.TLDeserializer, pna {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ eha(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // v94
    public final void B(int i, float f, float f2, w94 w94Var) {
        View view = ((uxa) this.b).b;
        if (view instanceof dm1) {
            ((dm1) view).V();
        } else {
            view.invalidate();
        }
    }

    @Override // jp5
    public final void G(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override // st7
    public final t5d R(View view, t5d t5dVar) {
        lfb lfbVar = (lfb) this.b;
        gs5 H0 = hm.H0(t5dVar, false);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) lfbVar.w.getLayoutParams();
        marginLayoutParams.topMargin = lfbVar.c ? 0 : t5dVar.d();
        marginLayoutParams.bottomMargin = lfbVar.c ? t5dVar.a.f(2).d : t5dVar.a();
        marginLayoutParams.leftMargin = H0.a;
        marginLayoutParams.rightMargin = H0.c;
        zeb zebVar = lfbVar.s;
        if (zebVar != null) {
            zebVar.requestLayout();
        }
        afb afbVar = lfbVar.w;
        if (afbVar != null) {
            afbVar.requestLayout();
        }
        return t5d.b;
    }

    @Override // lh7
    public final void a(String str) {
        z8b storiesController;
        zla zlaVar = ((zia) this.b).d;
        storiesController = zlaVar.getStoriesController();
        storiesController.q(zlaVar.m1, str, new tia(zlaVar, (byte) 1));
    }

    @Override // tu2
    public final void accept(Object obj) {
        ((hq5) this.b).c((w53) obj);
    }

    @Override // qx4
    public final void b(Canvas canvas) {
        rra rraVar = (rra) this.b;
        canvas.save();
        canvas.translate(rraVar.a.getX(), rraVar.a.getY());
        rraVar.a.draw(canvas);
        canvas.restore();
    }

    @Override // i58
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                kfc kfcVar = (kfc) obj;
                if (i != 1) {
                    if (i != 3) {
                        kfcVar.a(Boolean.FALSE, null);
                        break;
                    }
                } else {
                    kfcVar.a(Boolean.TRUE, null);
                    break;
                }
                break;
            case 11:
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
                wf2 wf2Var = (wf2) obj;
                if (i != 1) {
                    if (i != 3) {
                        wf2Var.a(Boolean.FALSE, null);
                        break;
                    }
                } else {
                    wf2Var.a(Boolean.TRUE, null);
                    break;
                }
                break;
        }
    }

    @Override // tyc
    public final void d(int i, int i2) {
        rpa rpaVar = (rpa) this.b;
        rpaVar.x = i;
        rpaVar.y = i2;
        fi9 fi9Var = rpaVar.M;
        if (fi9Var != null) {
            fi9Var.invalidate();
        }
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLRPC.PhotoSize lambda$readParams$0;
        TLRPC.PhotoSize lambda$readParams$02;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 27:
                lambda$readParams$0 = ((TLRPC.TL_stickerSet) obj).lambda$readParams$0(inputSerializedData, i, z);
                return lambda$readParams$0;
            default:
                lambda$readParams$02 = ((TLRPC.TL_stickerSet_layer143) obj).lambda$readParams$0(inputSerializedData, i, z);
                return lambda$readParams$02;
        }
    }

    @Override // xh2
    public final void e() {
        hha hhaVar = (hha) this.b;
        float progress = 1.0f - (hhaVar.d.getProgress() * 0.143f);
        df0 df0Var = hhaVar.a;
        df0Var.setScaleX(progress);
        df0Var.setScaleY(progress);
        hhaVar.invalidate();
    }

    @Override // ffb
    public final void f(float f, Canvas canvas, RectF rectF, boolean z) {
        Path path = (Path) this.b;
        if (z) {
            return;
        }
        path.rewind();
        float pow = (float) Math.pow(f, 2.0d);
        path.addCircle((rectF.right + hm.L(7.0f)) - (hm.L(14.0f) * pow), (rectF.bottom + hm.L(7.0f)) - (hm.L(14.0f) * pow), hm.L(11.0f), Path.Direction.CW);
        canvas.clipPath(path, Region.Op.DIFFERENCE);
    }

    @Override // pna
    public final float g(RecyclerView recyclerView) {
        return rna.j(recyclerView);
    }

    @Override // msa
    public final void h(isa isaVar, float f, float f2) {
        cab cabVar = (cab) this.b;
        if (cabVar.v.y) {
            return;
        }
        isaVar.q = new aab(cabVar, (byte) 2);
        float sqrt = (float) Math.sqrt(Math.pow(r0.getHeight(), 2.0d) + Math.pow(r0.getWidth(), 2.0d));
        ArrayList arrayList = cabVar.i;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((isa) obj).j(f, f2, sqrt, false);
        }
    }

    @Override // lfc
    public final Object i(Integer num, Object obj) {
        return (CharSequence) ((sb) this.b).a((Integer) obj);
    }

    @Override // h9b
    public final void j(boolean z) {
        s8b s8bVar = (s8b) this.b;
        if (z) {
            s8bVar.p(30, false);
        }
    }

    @Override // pna
    public final RecyclerView k(View view) {
        ((g2b) this.b).getClass();
        return ((e2b) view).a;
    }

    @Override // pfc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        e S;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 9:
                ((e0b) obj3).S((ArrayList) obj, (Integer) obj2, (Long) number, (ArrayList) serializable, (ArrayList) serializable2);
                break;
            case 13:
                e2b e2bVar = (e2b) obj3;
                ebc ebcVar = (ebc) obj;
                Object obj4 = ebcVar.H;
                if (!(obj4 instanceof TL_stars.StarsTransaction)) {
                    if ((obj4 instanceof TL_wallet.walletTransaction) && (S = LaunchActivity.S()) != null) {
                        S.presentFragment(new ytc());
                        break;
                    }
                } else {
                    h2b.l1(e2bVar.getContext(), false, 0L, e2bVar.c, (TL_stars.StarsTransaction) ebcVar.H, e2bVar.b);
                    break;
                }
                break;
            default:
                ((bib) obj3).a0((ebc) obj);
                break;
        }
    }

    @Override // gz2
    public final void o(long j) {
        ((gxa) this.b).f();
    }

    @Override // org.telegram.messenger.camera.CameraController.VideoTakeCallback
    public final void onFinishVideoRecording(String str, long j) {
        sdb sdbVar = (sdb) this.b;
        seb sebVar = sdbVar.a;
        k89 k89Var = sebVar.P0;
        int i = sebVar.c;
        if (k89Var != null) {
            k89Var.g(true);
        }
        if (sebVar.q0()) {
            sebVar.s.d();
        }
        if (sebVar.H1 == null || sebVar.C0 == null) {
            return;
        }
        sebVar.R1 = false;
        sebVar.S1 = false;
        d19 d19Var = sebVar.D0;
        if (d19Var != null) {
            d19Var.f(false);
        }
        if (j <= 800) {
            sebVar.f(false, true);
            sebVar.d0(false);
            sebVar.K0.b(false, true);
            k89 k89Var2 = sebVar.P0;
            if (k89Var2 != null) {
                k89Var2.g(true);
            }
            try {
                sebVar.H1.delete();
                sebVar.H1 = null;
            } catch (Exception e) {
                fd4.g(e, true);
            }
            if (str != null) {
                try {
                    new File(str).delete();
                    return;
                } catch (Exception e2) {
                    fd4.g(e2, true);
                    return;
                }
            }
            return;
        }
        sebVar.i0(false, true);
        zab o = zab.o(sebVar.H1, str, j);
        o.J0 = sebVar.w0;
        o.K0 = sebVar.x0;
        o.A();
        sebVar.f(false, true);
        sebVar.d0(false);
        sebVar.K0.b(false, true);
        k89 k89Var3 = sebVar.P0;
        if (k89Var3 != null) {
            k89Var3.g(true);
        }
        if (!sebVar.B0.i()) {
            sebVar.L1 = o;
            ycb.a(i, o);
            sebVar.M1 = false;
            int videoWidth = sebVar.C0.getVideoWidth();
            int videoHeight = sebVar.C0.getVideoHeight();
            if (videoWidth > 0 && videoHeight > 0) {
                zab zabVar = sebVar.L1;
                zabVar.k0 = videoWidth;
                zabVar.l0 = videoHeight;
                zabVar.z();
            }
            sebVar.K(new qdb(sdbVar, (byte) 3), 0L);
            return;
        }
        sebVar.H1 = null;
        o.P = 1.0f;
        if (sebVar.B0.l(o)) {
            zab a = zab.a(sebVar.B0.getLayout(), sebVar.B0.getContent());
            sebVar.L1 = a;
            ycb.a(i, a);
            sebVar.M1 = false;
            int videoWidth2 = sebVar.C0.getVideoWidth();
            int videoHeight2 = sebVar.C0.getVideoHeight();
            if (videoWidth2 > 0 && videoHeight2 > 0) {
                zab zabVar2 = sebVar.L1;
                zabVar2.k0 = videoWidth2;
                zabVar2.l0 = videoHeight2;
                zabVar2.z();
            }
        }
        sebVar.m0(true);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 15:
                i71 i71Var = (i71) obj2;
                chb chbVar = (chb) obj;
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < chbVar.a.size(); i++) {
                    bhb bhbVar = (bhb) chbVar.a.get(i);
                    g6b g6bVar = new g6b();
                    g6bVar.a = bhbVar.a;
                    g6bVar.b = bhbVar.d;
                    g6bVar.c = bhbVar.e;
                    g6bVar.d = bhbVar.b;
                    g6bVar.e = bhbVar.c;
                    arrayList.add(g6bVar);
                }
                i71Var.a(arrayList);
                break;
            default:
                h6b h6bVar = (h6b) obj2;
                List list = (List) obj;
                if (list.size() <= 0) {
                    fd4.b("objimg: no objects");
                    break;
                } else {
                    int i2 = ((co5) list.get(0)).c;
                    String[] strArr = cye.a;
                    String str = null;
                    if (strArr == null) {
                        strArr = new String[]{"👥", "🔥", "📚", "🏔", "🧊", "🍱", null, "🚰", "🧸", "🗿", "🍔", "🚜", "🛷", "🐠", "🎪", null, "🪑", "🧔", "🌉", "🩰", "🐦", "🚣", "🏞", null, "🏭", "🎓", "🍶", "🌿", "🌸", "🛋", "😎", "🏗", "🎡", "🐠", "🤿", "🐶", "⛵", "🎨", "🏆", "🧗", "🏸", "🦁", "🚲", "🏟", null, "⛵", "🙂", "🏄", "🍟", "🌇", "🌭", "🩳", "🚌", "🐂", "🌌", "🐹", "🪨", "👥", "👗", "👣", null, "🐻", "🍽", "🗼", "🧱", "🗑", "👤", "🏄", "👙", "🎢", "🏕", "🎠", "🚽", "😆", "🎈", "🎤", "👗", "🚧", "📦", "🐠", "🧺", "🌼", "🛒", "🥊", "💍", "💎", "🎰", "🚗", "🪜", "💻", "🍳", "📽️", "🪑", "🖼", "🍷", "🚢", "🛳", "👥", "🧗", "🕳", "👔", "🛠", "🌊", "🤡", "🎉", "🚴", "☄️", "🎓", "🏟", "🎄", "⛪", "🕰", "👨", "🐄", "🌴", "🖥", "🥌", "🍲", "🐱", "🧃", "🍚", null, "👥", "🏙", null, "🧸", "🍪", "🟩", "🕎", "🧶", "🛹", "✂️", "💅", "🥤", "🍴", "📜", null, "👘", "🧸", "📱", "🚦", "❄️", "🇵🇷", "⛓", "💃", "🏜", "🎅", "🦃", "🤵", "👄", "🏜", "🦕", "👳\u200d♂️", "🔥", "🛏", "🥽", "🐉", "🛋", "🛷", "🧢", "📋", "🎩", "🍨", "🐎", "🧶", "👕", "🧣", "🏖", "⚽", "🖤", "🎧", "🏛", "🚘", "🛹", "🦢", "🍖", "🥅", "🧁", "🐕", "🚤", "🌳", "☕", "⚽", "🧸", "🍲", "🧍", "📖", "🍉", "🍜", "✨", "💼", "🌳", "🐕", "🌲", "🚩", "⛵", "🦶", "🧥", null, "🛏", null, "🛁", "🗻", "🤸\u200d♀️", "👂", "🌸", "🐚", "👵", "🏛", "👁️", "🛏", "⚖️", "🎒", "🐎", "✨", "🛸", "💇", "🧸", "👥", "🪟", "🌟", "🐱", "🐄", "🐞", "❄️", "💍", "🚪", "💎", "🧶", "🏺", "🧥", "❤️", "💪", "🏍", "💰", "🕌", "🍽", "💃", "🛶", "🏖", "🧾", "🏞", "🚨", "🐴", "🧥", "📯", "⌚", "🧱", "🤿", "👖", "🏊", "🎸", "🎭", "🤘", "🌕", "🧥", "💍", "📱", "🪖", "🍽", "🎉", "🌌", "📰", "🗞", null, "🎹", "🪴", "🛂", "🐧", "🐕", "🏰", "🏵", "🏇", "📝", "🎶", "⛵", "🍕", "🐾", "🧵", "🐦", "🛹", "🏄", "🏉", "💄", "🏞", "🏁", "🚣", "🛣", "🏃", "🛋", "🏠", "⭐", "🏅", "👟", "🚤", "🪐", "😴", "🤲", "🏊", "🏫", "🍣", "🛋", "🦸", "😎", "⛷", "🚢", "🎵", "📚", "🏙", "🌋", "📺", "🐎", "💉", "🚆", "🚪", "🥤", "🚗", "👜", "💡", "🎫", "🍷", "🍗", "🎡", "🏄", "💻", null, null, "🏡", "🎣", "❤️", "🌱", "☕", "🍞", "🏖", null, "🏛", "🚁", "⛰", "🦆", "🌱", "🐢", "🐊", "🎶", "👟", "🧶", "💍", "🎤", "🎡", "🏂", "🚤", "🧱", "🚀", "🏠", "🏖", "🌈", "🌿", "👨", "🌷", "👗", "🏞", "🐶", "🦸", "🌸", "🍽", "🔊", "⛪", "🏢", "✈️", "🐾", "🐂", "🪑", "🛕", "🦋", "👠", "🏃", "🪡", "🍳", "🏰", "🌌", "🐛", "🏎", null, "✈️", "🚣", "🧵", "🤵", "🎢", "🍲", "🥦", "🚲", "👖", "🪴", "🗄", "🎂", "💺", "✈️", null, "🌫", "🎆", "🚜", "🦭", "📚", "💇", "⚡", "🚐", "🐱", "🚗", "👖", "🌾", "🤿", "☔", "🛣", "⛵", "🐶", "🔳", "🍽", "👰", "💧", null, "🍴", "🚙", "👶", "👓", "🚗", "✈️", "✋", "🐎", "🏞", "🍽", "⚾", "🍷", "👰", "🌿", "🥧", "🎒", "🃏", "🦹", "🪖", "🛶", "🤳", "🛺", "🏚", "🏹", "🚀", null, "⛈", "⛑"};
                        cye.a = strArr;
                    }
                    if (i2 >= 0 && i2 < strArr.length) {
                        str = strArr[i2];
                    }
                    h6bVar.d0 = str;
                    StringBuilder sb = new StringBuilder("objimg: detected #");
                    sb.append(((co5) list.get(0)).c);
                    sb.append(" ");
                    sb.append(h6bVar.d0);
                    sb.append(" ");
                    mk9.s(((co5) list.get(0)).a, sb);
                    uw3.g(h6bVar.d0);
                    break;
                }
                break;
        }
    }

    @Override // pna
    public final /* synthetic */ void q(RecyclerView recyclerView) {
        mk9.d(recyclerView);
    }

    @Override // jp5
    public final void t(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 18:
                r7b r7bVar = (r7b) obj;
                r7bVar.e.presentFragment(new StickersActivity(r7bVar.d ? 1 : 0, null));
                ieVar.dismiss();
                break;
            default:
                hm.t1((s7b) obj);
                ieVar.dismiss();
                break;
        }
    }

    @Override // jp5
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        int v;
        s67 s67Var;
        q49 y;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                dma dmaVar = (dma) obj;
                ImageReceiver imageReceiver2 = dmaVar.d;
                ImageReceiver imageReceiver3 = dmaVar.c;
                if (z && !z2 && (s67Var = dmaVar.n) != null && s67Var.t2() && imageReceiver3.n() != null) {
                    if (imageReceiver2.n() != null) {
                        imageReceiver2.n().recycle();
                    }
                    imageReceiver2.f0(Utilities.D(imageReceiver3.n(), false));
                }
                if (z && !z2 && dmaVar.x0 && imageReceiver3.n() != null) {
                    int I0 = hm.I0(imageReceiver3.n());
                    dmaVar.a = I0;
                    CheckBoxBase checkBoxBase = dmaVar.Q;
                    if (checkBoxBase != null && checkBoxBase.x != (v = brb.v(I0, brb.p1(0.25f, -1)))) {
                        checkBoxBase.x = v;
                        checkBoxBase.b();
                        break;
                    }
                }
                break;
            default:
                s6b s6bVar = (s6b) obj;
                if (z && !z2 && (y = imageReceiver.y()) != null) {
                    s6bVar.q(y);
                    break;
                }
                break;
        }
    }

    private final void p(ImageReceiver imageReceiver) {
    }

    private final void r(ImageReceiver imageReceiver) {
    }

    private final void l(int i, Drawable drawable) {
    }

    private final void n(int i, Drawable drawable) {
    }

    @Override // v94
    public final void X(float f, int i) {
    }
}
