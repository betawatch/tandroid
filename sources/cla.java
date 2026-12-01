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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class cla implements ti7, oq5, e1d, mhc, ny4, ez2, z94, qhc, j78, xf0, OnSuccessListener, ed, hhb, pua, CameraController.VideoTakeCallback, uv7, ru2, Vector.TLDeserializer, upa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cla(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // oq5
    public final void B0(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override // oq5
    public final void L(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override // ti7
    public final void a(String str) {
        dbb storiesController;
        eoa eoaVar = ((ela) this.b).d;
        storiesController = eoaVar.getStoriesController();
        storiesController.q(eoaVar.m1, str, new xka(eoaVar, (byte) 1));
    }

    @Override // ru2
    public final void accept(Object obj) {
        ((mr5) this.b).c((v53) obj);
    }

    @Override // ny4
    public final void b(Canvas canvas) {
        uta utaVar = (uta) this.b;
        canvas.save();
        canvas.translate(utaVar.a.getX(), utaVar.a.getY());
        utaVar.a.draw(canvas);
        canvas.restore();
    }

    @Override // oq5
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        int v;
        a87 a87Var;
        r69 y;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                ioa ioaVar = (ioa) obj;
                ImageReceiver imageReceiver2 = ioaVar.d;
                ImageReceiver imageReceiver3 = ioaVar.c;
                if (z && !z2 && (a87Var = ioaVar.n) != null && a87Var.t2() && imageReceiver3.n() != null) {
                    if (imageReceiver2.n() != null) {
                        imageReceiver2.n().recycle();
                    }
                    imageReceiver2.f0(Utilities.D(imageReceiver3.n(), false));
                }
                if (z && !z2 && ioaVar.x0 && imageReceiver3.n() != null) {
                    int J0 = gl.J0(imageReceiver3.n());
                    ioaVar.a = J0;
                    CheckBoxBase checkBoxBase = ioaVar.Q;
                    if (checkBoxBase != null && checkBoxBase.x != (v = ctb.v(J0, ctb.p1(0.25f, -1)))) {
                        checkBoxBase.x = v;
                        checkBoxBase.b();
                        break;
                    }
                }
                break;
            default:
                w8b w8bVar = (w8b) obj;
                if (z && !z2 && (y = imageReceiver.y()) != null) {
                    w8bVar.q(y);
                    break;
                }
                break;
        }
    }

    @Override // j78
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                lhc lhcVar = (lhc) obj;
                if (i != 1) {
                    if (i != 3) {
                        lhcVar.a(Boolean.FALSE, null);
                        break;
                    }
                } else {
                    lhcVar.a(Boolean.TRUE, null);
                    break;
                }
                break;
            case 9:
                xx4 xx4Var = (xx4) obj;
                if (i != 1) {
                    if (i != 3) {
                        xx4Var.a(Boolean.FALSE, null);
                        break;
                    }
                } else {
                    xx4Var.a(Boolean.TRUE, null);
                    break;
                }
                break;
            default:
                tf2 tf2Var = (tf2) obj;
                if (i != 1) {
                    if (i != 3) {
                        tf2Var.a(Boolean.FALSE, null);
                        break;
                    }
                } else {
                    tf2Var.a(Boolean.TRUE, null);
                    break;
                }
                break;
        }
    }

    @Override // upa
    public final float d(RecyclerView recyclerView) {
        return wpa.j(recyclerView);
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

    @Override // pua
    public final void e(lua luaVar, float f, float f2) {
        fcb fcbVar = (fcb) this.b;
        if (fcbVar.v.y) {
            return;
        }
        luaVar.q = new ecb(fcbVar, (byte) 2);
        float sqrt = (float) Math.sqrt(Math.pow(r0.getHeight(), 2.0d) + Math.pow(r0.getWidth(), 2.0d));
        ArrayList arrayList = fcbVar.i;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((lua) obj).k(f, f2, sqrt, false);
        }
    }

    @Override // upa
    public final RecyclerView f(View view) {
        ((k4b) this.b).getClass();
        return ((i4b) view).a;
    }

    @Override // mhc
    public final Object g(Integer num, Object obj) {
        return (CharSequence) ((rb) this.b).a((Integer) obj);
    }

    @Override // hhb
    public final void h(float f, Canvas canvas, RectF rectF, boolean z) {
        Path path = (Path) this.b;
        if (z) {
            return;
        }
        path.rewind();
        float pow = (float) Math.pow(f, 2.0d);
        path.addCircle((rectF.right + gl.M(7.0f)) - (gl.M(14.0f) * pow), (rectF.bottom + gl.M(7.0f)) - (gl.M(14.0f) * pow), gl.M(11.0f), Path.Direction.CW);
        canvas.clipPath(path, Region.Op.DIFFERENCE);
    }

    @Override // e1d
    public final void i(int i, int i2) {
        vra vraVar = (vra) this.b;
        vraVar.x = i;
        vraVar.y = i2;
        hv8 hv8Var = vraVar.M;
        if (hv8Var != null) {
            hv8Var.invalidate();
        }
    }

    @Override // qhc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        e S;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 7:
                ((i2b) obj3).S((ArrayList) obj, (Integer) obj2, (Long) number, (ArrayList) serializable, (ArrayList) serializable2);
                break;
            case 11:
                i4b i4bVar = (i4b) obj3;
                fdc fdcVar = (fdc) obj;
                Object obj4 = fdcVar.H;
                if (!(obj4 instanceof TL_stars.StarsTransaction)) {
                    if ((obj4 instanceof TL_wallet.walletTransaction) && (S = LaunchActivity.S()) != null) {
                        S.presentFragment(new cwc());
                        break;
                    }
                } else {
                    l4b.k1(i4bVar.getContext(), false, 0L, i4bVar.c, (TL_stars.StarsTransaction) fdcVar.H, i4bVar.b);
                    break;
                }
                break;
            default:
                ((dkb) obj3).Z((fdc) obj);
                break;
        }
    }

    @Override // ez2
    public final void m(long j) {
        ((kza) this.b).f();
    }

    @Override // org.telegram.messenger.camera.CameraController.VideoTakeCallback
    public final void onFinishVideoRecording(String str, long j) {
        ufb ufbVar = (ufb) this.b;
        ugb ugbVar = ufbVar.a;
        la9 la9Var = ugbVar.P0;
        int i = ugbVar.c;
        if (la9Var != null) {
            la9Var.g(true);
        }
        if (ugbVar.q0()) {
            ugbVar.s.d();
        }
        if (ugbVar.H1 == null || ugbVar.C0 == null) {
            return;
        }
        ugbVar.R1 = false;
        ugbVar.S1 = false;
        uc1 uc1Var = ugbVar.D0;
        if (uc1Var != null) {
            uc1Var.g(false);
        }
        if (j <= 800) {
            ugbVar.f(false, true);
            ugbVar.d0(false);
            ugbVar.K0.b(false, true);
            la9 la9Var2 = ugbVar.P0;
            if (la9Var2 != null) {
                la9Var2.g(true);
            }
            try {
                ugbVar.H1.delete();
                ugbVar.H1 = null;
            } catch (Exception e) {
                ae4.g(e, true);
            }
            if (str != null) {
                try {
                    new File(str).delete();
                    return;
                } catch (Exception e2) {
                    ae4.g(e2, true);
                    return;
                }
            }
            return;
        }
        ugbVar.i0(false, true);
        cdb o = cdb.o(ugbVar.H1, str, j);
        o.J0 = ugbVar.w0;
        o.K0 = ugbVar.x0;
        o.A();
        ugbVar.f(false, true);
        ugbVar.d0(false);
        ugbVar.K0.b(false, true);
        la9 la9Var3 = ugbVar.P0;
        if (la9Var3 != null) {
            la9Var3.g(true);
        }
        if (!ugbVar.B0.i()) {
            ugbVar.L1 = o;
            afb.a(i, o);
            ugbVar.M1 = false;
            int videoWidth = ugbVar.C0.getVideoWidth();
            int videoHeight = ugbVar.C0.getVideoHeight();
            if (videoWidth > 0 && videoHeight > 0) {
                cdb cdbVar = ugbVar.L1;
                cdbVar.k0 = videoWidth;
                cdbVar.l0 = videoHeight;
                cdbVar.z();
            }
            ugbVar.K(new sfb(ufbVar, (byte) 3), 0L);
            return;
        }
        ugbVar.H1 = null;
        o.P = 1.0f;
        if (ugbVar.B0.l(o)) {
            cdb a = cdb.a(ugbVar.B0.getLayout(), ugbVar.B0.getContent());
            ugbVar.L1 = a;
            afb.a(i, a);
            ugbVar.M1 = false;
            int videoWidth2 = ugbVar.C0.getVideoWidth();
            int videoHeight2 = ugbVar.C0.getVideoHeight();
            if (videoWidth2 > 0 && videoHeight2 > 0) {
                cdb cdbVar2 = ugbVar.L1;
                cdbVar2.k0 = videoWidth2;
                cdbVar2.l0 = videoHeight2;
                cdbVar2.z();
            }
        }
        ugbVar.m0(true);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 13:
                u61 u61Var = (u61) obj2;
                ejb ejbVar = (ejb) obj;
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < ejbVar.a.size(); i++) {
                    djb djbVar = (djb) ejbVar.a.get(i);
                    k8b k8bVar = new k8b();
                    k8bVar.a = djbVar.a;
                    k8bVar.b = djbVar.d;
                    k8bVar.c = djbVar.e;
                    k8bVar.d = djbVar.b;
                    k8bVar.e = djbVar.c;
                    arrayList.add(k8bVar);
                }
                u61Var.a(arrayList);
                break;
            default:
                l8b l8bVar = (l8b) obj2;
                List list = (List) obj;
                if (list.size() <= 0) {
                    ae4.b("objimg: no objects");
                    break;
                } else {
                    int i2 = ((ip5) list.get(0)).c;
                    String[] strArr = o0f.a;
                    String str = null;
                    if (strArr == null) {
                        strArr = new String[]{"👥", "🔥", "📚", "🏔", "🧊", "🍱", null, "🚰", "🧸", "🗿", "🍔", "🚜", "🛷", "🐠", "🎪", null, "🪑", "🧔", "🌉", "🩰", "🐦", "🚣", "🏞", null, "🏭", "🎓", "🍶", "🌿", "🌸", "🛋", "😎", "🏗", "🎡", "🐠", "🤿", "🐶", "⛵", "🎨", "🏆", "🧗", "🏸", "🦁", "🚲", "🏟", null, "⛵", "🙂", "🏄", "🍟", "🌇", "🌭", "🩳", "🚌", "🐂", "🌌", "🐹", "🪨", "👥", "👗", "👣", null, "🐻", "🍽", "🗼", "🧱", "🗑", "👤", "🏄", "👙", "🎢", "🏕", "🎠", "🚽", "😆", "🎈", "🎤", "👗", "🚧", "📦", "🐠", "🧺", "🌼", "🛒", "🥊", "💍", "💎", "🎰", "🚗", "🪜", "💻", "🍳", "📽️", "🪑", "🖼", "🍷", "🚢", "🛳", "👥", "🧗", "🕳", "👔", "🛠", "🌊", "🤡", "🎉", "🚴", "☄️", "🎓", "🏟", "🎄", "⛪", "🕰", "👨", "🐄", "🌴", "🖥", "🥌", "🍲", "🐱", "🧃", "🍚", null, "👥", "🏙", null, "🧸", "🍪", "🟩", "🕎", "🧶", "🛹", "✂️", "💅", "🥤", "🍴", "📜", null, "👘", "🧸", "📱", "🚦", "❄️", "🇵🇷", "⛓", "💃", "🏜", "🎅", "🦃", "🤵", "👄", "🏜", "🦕", "👳\u200d♂️", "🔥", "🛏", "🥽", "🐉", "🛋", "🛷", "🧢", "📋", "🎩", "🍨", "🐎", "🧶", "👕", "🧣", "🏖", "⚽", "🖤", "🎧", "🏛", "🚘", "🛹", "🦢", "🍖", "🥅", "🧁", "🐕", "🚤", "🌳", "☕", "⚽", "🧸", "🍲", "🧍", "📖", "🍉", "🍜", "✨", "💼", "🌳", "🐕", "🌲", "🚩", "⛵", "🦶", "🧥", null, "🛏", null, "🛁", "🗻", "🤸\u200d♀️", "👂", "🌸", "🐚", "👵", "🏛", "👁️", "🛏", "⚖️", "🎒", "🐎", "✨", "🛸", "💇", "🧸", "👥", "🪟", "🌟", "🐱", "🐄", "🐞", "❄️", "💍", "🚪", "💎", "🧶", "🏺", "🧥", "❤️", "💪", "🏍", "💰", "🕌", "🍽", "💃", "🛶", "🏖", "🧾", "🏞", "🚨", "🐴", "🧥", "📯", "⌚", "🧱", "🤿", "👖", "🏊", "🎸", "🎭", "🤘", "🌕", "🧥", "💍", "📱", "🪖", "🍽", "🎉", "🌌", "📰", "🗞", null, "🎹", "🪴", "🛂", "🐧", "🐕", "🏰", "🏵", "🏇", "📝", "🎶", "⛵", "🍕", "🐾", "🧵", "🐦", "🛹", "🏄", "🏉", "💄", "🏞", "🏁", "🚣", "🛣", "🏃", "🛋", "🏠", "⭐", "🏅", "👟", "🚤", "🪐", "😴", "🤲", "🏊", "🏫", "🍣", "🛋", "🦸", "😎", "⛷", "🚢", "🎵", "📚", "🏙", "🌋", "📺", "🐎", "💉", "🚆", "🚪", "🥤", "🚗", "👜", "💡", "🎫", "🍷", "🍗", "🎡", "🏄", "💻", null, null, "🏡", "🎣", "❤️", "🌱", "☕", "🍞", "🏖", null, "🏛", "🚁", "⛰", "🦆", "🌱", "🐢", "🐊", "🎶", "👟", "🧶", "💍", "🎤", "🎡", "🏂", "🚤", "🧱", "🚀", "🏠", "🏖", "🌈", "🌿", "👨", "🌷", "👗", "🏞", "🐶", "🦸", "🌸", "🍽", "🔊", "⛪", "🏢", "✈️", "🐾", "🐂", "🪑", "🛕", "🦋", "👠", "🏃", "🪡", "🍳", "🏰", "🌌", "🐛", "🏎", null, "✈️", "🚣", "🧵", "🤵", "🎢", "🍲", "🥦", "🚲", "👖", "🪴", "🗄", "🎂", "💺", "✈️", null, "🌫", "🎆", "🚜", "🦭", "📚", "💇", "⚡", "🚐", "🐱", "🚗", "👖", "🌾", "🤿", "☔", "🛣", "⛵", "🐶", "🔳", "🍽", "👰", "💧", null, "🍴", "🚙", "👶", "👓", "🚗", "✈️", "✋", "🐎", "🏞", "🍽", "⚾", "🍷", "👰", "🌿", "🥧", "🎒", "🃏", "🦹", "🪖", "🛶", "🤳", "🛺", "🏚", "🏹", "🚀", null, "⛈", "⛑"};
                        o0f.a = strArr;
                    }
                    if (i2 >= 0 && i2 < strArr.length) {
                        str = strArr[i2];
                    }
                    l8bVar.d0 = str;
                    StringBuilder sb = new StringBuilder("objimg: detected #");
                    sb.append(((ip5) list.get(0)).c);
                    sb.append(" ");
                    sb.append(l8bVar.d0);
                    sb.append(" ");
                    mm9.r(((ip5) list.get(0)).a, sb);
                    zw3.g(l8bVar.d0);
                    break;
                }
                break;
        }
    }

    @Override // upa
    public final /* synthetic */ void p(RecyclerView recyclerView) {
        mm9.d(recyclerView);
    }

    @Override // uv7
    public final e8d q0(View view, e8d e8dVar) {
        nhb nhbVar = (nhb) this.b;
        lt5 I0 = gl.I0(e8dVar, false);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) nhbVar.w.getLayoutParams();
        marginLayoutParams.topMargin = nhbVar.c ? 0 : e8dVar.d();
        marginLayoutParams.bottomMargin = nhbVar.c ? e8dVar.a.f(2).d : e8dVar.a();
        marginLayoutParams.leftMargin = I0.a;
        marginLayoutParams.rightMargin = I0.c;
        bhb bhbVar = nhbVar.s;
        if (bhbVar != null) {
            bhbVar.requestLayout();
        }
        chb chbVar = nhbVar.w;
        if (chbVar != null) {
            chbVar.requestLayout();
        }
        return e8d.b;
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        int i2;
        int i3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 16:
                v9b v9bVar = (v9b) obj;
                v9bVar.e.presentFragment(new StickersActivity(v9bVar.d ? 1 : 0, null));
                hdVar.dismiss();
                break;
            case 17:
                gl.u1((w9b) obj);
                hdVar.dismiss();
                break;
            case 28:
                ThemeActivity themeActivity = ((mtb) obj).a;
                boolean C0 = themeActivity.C0(gl.P1() ? 18 : 16);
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
                    btb O0 = ctb.O0("Blue");
                    btb B0 = ctb.B0();
                    SparseArray sparseArray = O0.b0;
                    byte b2 = ctb.n;
                    atb atbVar = (atb) sparseArray.get(b2);
                    if (atbVar != null) {
                        xsb xsbVar = new xsb();
                        xsbVar.c = "d";
                        xsbVar.a = "Blue_99_wp.jpg";
                        xsbVar.b = "Blue_99_wp.jpg";
                        atbVar.y = xsbVar;
                        O0.v(xsbVar);
                    }
                    if (O0 == B0) {
                        if (O0.Z == b2) {
                            ctb.s1(true);
                            break;
                        } else {
                            ctb.I1(B0, themeActivity.f == 1, b2, null);
                            themeActivity.a.g(themeActivity.r0);
                            break;
                        }
                    } else {
                        O0.u(b2);
                        ctb.x1(O0, true, false, true, false, false);
                        themeActivity.c.H1(O0, null);
                        themeActivity.c.C0(0);
                        break;
                    }
                }
                break;
            default:
                svb svbVar = ((wub) obj).a;
                btb btbVar = svbVar.g0;
                ctb.j0(btbVar, svbVar.w, true);
                ctb.o();
                ctb.r1(false, false);
                nr7.e().k(nr7.w4, btbVar, Boolean.valueOf(svbVar.h0), null, -1);
                svbVar.finishFragment();
                break;
        }
    }

    @Override // z94
    public final void v(int i, float f, float f2, aa4 aa4Var) {
        View view = ((yza) this.b).b;
        if (view instanceof rl1) {
            ((rl1) view).U();
        } else {
            view.invalidate();
        }
    }

    private final void n(ImageReceiver imageReceiver) {
    }

    private final void o(ImageReceiver imageReceiver) {
    }

    private final void j(int i, Drawable drawable) {
    }

    private final void l(int i, Drawable drawable) {
    }

    @Override // z94
    public final void D(float f, int i) {
    }
}
