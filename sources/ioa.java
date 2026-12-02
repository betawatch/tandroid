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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class ioa implements nq5, f1d, phc, my4, ez2, y94, thc, k78, xf0, OnSuccessListener, ed, ihb, qua, CameraController.VideoTakeCallback, vv7, ru2, Vector.TLDeserializer, vpa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ioa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // nq5
    public final void B0(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override // nq5
    public final void L(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override // my4
    public final void a(Canvas canvas) {
        vta vtaVar = (vta) this.b;
        canvas.save();
        canvas.translate(vtaVar.a.getX(), vtaVar.a.getY());
        vtaVar.a.draw(canvas);
        canvas.restore();
    }

    @Override // ru2
    public final void accept(Object obj) {
        ((lr5) this.b).c((v53) obj);
    }

    @Override // vpa
    public final float b(RecyclerView recyclerView) {
        return xpa.j(recyclerView);
    }

    @Override // nq5
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        int v;
        z77 z77Var;
        t69 y;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                joa joaVar = (joa) obj;
                ImageReceiver imageReceiver2 = joaVar.d;
                ImageReceiver imageReceiver3 = joaVar.c;
                if (z && !z2 && (z77Var = joaVar.n) != null && z77Var.t2() && imageReceiver3.n() != null) {
                    if (imageReceiver2.n() != null) {
                        imageReceiver2.n().recycle();
                    }
                    imageReceiver2.f0(Utilities.D(imageReceiver3.n(), false));
                }
                if (z && !z2 && joaVar.x0 && imageReceiver3.n() != null) {
                    int J0 = gl.J0(imageReceiver3.n());
                    joaVar.a = J0;
                    CheckBoxBase checkBoxBase = joaVar.Q;
                    if (checkBoxBase != null && checkBoxBase.x != (v = etb.v(J0, etb.p1(0.25f, -1)))) {
                        checkBoxBase.x = v;
                        checkBoxBase.b();
                        break;
                    }
                }
                break;
            default:
                x8b x8bVar = (x8b) obj;
                if (z && !z2 && (y = imageReceiver.y()) != null) {
                    x8bVar.q(y);
                    break;
                }
                break;
        }
    }

    @Override // k78
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                ohc ohcVar = (ohc) obj;
                if (i != 1) {
                    if (i != 3) {
                        ohcVar.a(Boolean.FALSE, null);
                        break;
                    }
                } else {
                    ohcVar.a(Boolean.TRUE, null);
                    break;
                }
                break;
            case 8:
                wx4 wx4Var = (wx4) obj;
                if (i != 1) {
                    if (i != 3) {
                        wx4Var.a(Boolean.FALSE, null);
                        break;
                    }
                } else {
                    wx4Var.a(Boolean.TRUE, null);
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

    @Override // qua
    public final void d(mua muaVar, float f, float f2) {
        gcb gcbVar = (gcb) this.b;
        if (gcbVar.v.y) {
            return;
        }
        muaVar.q = new fcb(gcbVar, (byte) 2);
        float sqrt = (float) Math.sqrt(Math.pow(r0.getHeight(), 2.0d) + Math.pow(r0.getWidth(), 2.0d));
        ArrayList arrayList = gcbVar.i;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((mua) obj).k(f, f2, sqrt, false);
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

    @Override // f1d
    public final void e(int i, int i2) {
        wra wraVar = (wra) this.b;
        wraVar.x = i;
        wraVar.y = i2;
        iv8 iv8Var = wraVar.M;
        if (iv8Var != null) {
            iv8Var.invalidate();
        }
    }

    @Override // thc
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        e S;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 6:
                ((j2b) obj3).S((ArrayList) obj, (Integer) obj2, (Long) number, (ArrayList) serializable, (ArrayList) serializable2);
                break;
            case 10:
                j4b j4bVar = (j4b) obj3;
                hdc hdcVar = (hdc) obj;
                Object obj4 = hdcVar.H;
                if (!(obj4 instanceof TL_stars.StarsTransaction)) {
                    if ((obj4 instanceof TL_wallet.walletTransaction) && (S = LaunchActivity.S()) != null) {
                        S.presentFragment(new dwc());
                        break;
                    }
                } else {
                    m4b.l1(j4bVar.getContext(), false, 0L, j4bVar.c, (TL_stars.StarsTransaction) hdcVar.H, j4bVar.b);
                    break;
                }
                break;
            case 23:
                ((ekb) obj3).a0((hdc) obj);
                break;
            default:
                ((ayb) obj3).a0((hdc) obj, (View) obj2);
                break;
        }
    }

    @Override // phc
    public final Object g(Integer num, Object obj) {
        return (CharSequence) ((rb) this.b).a((Integer) obj);
    }

    @Override // ihb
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

    @Override // vpa
    public final RecyclerView i(View view) {
        ((l4b) this.b).getClass();
        return ((j4b) view).a;
    }

    @Override // ez2
    public final void k(long j) {
        ((lza) this.b).f();
    }

    @Override // org.telegram.messenger.camera.CameraController.VideoTakeCallback
    public final void onFinishVideoRecording(String str, long j) {
        vfb vfbVar = (vfb) this.b;
        vgb vgbVar = vfbVar.a;
        ma9 ma9Var = vgbVar.P0;
        int i = vgbVar.c;
        if (ma9Var != null) {
            ma9Var.g(true);
        }
        if (vgbVar.q0()) {
            vgbVar.s.d();
        }
        if (vgbVar.H1 == null || vgbVar.C0 == null) {
            return;
        }
        vgbVar.R1 = false;
        vgbVar.S1 = false;
        uc1 uc1Var = vgbVar.D0;
        if (uc1Var != null) {
            uc1Var.g(false);
        }
        if (j <= 800) {
            vgbVar.f(false, true);
            vgbVar.d0(false);
            vgbVar.K0.b(false, true);
            ma9 ma9Var2 = vgbVar.P0;
            if (ma9Var2 != null) {
                ma9Var2.g(true);
            }
            try {
                vgbVar.H1.delete();
                vgbVar.H1 = null;
            } catch (Exception e) {
                zd4.g(e, true);
            }
            if (str != null) {
                try {
                    new File(str).delete();
                    return;
                } catch (Exception e2) {
                    zd4.g(e2, true);
                    return;
                }
            }
            return;
        }
        vgbVar.i0(false, true);
        ddb o = ddb.o(vgbVar.H1, str, j);
        o.J0 = vgbVar.w0;
        o.K0 = vgbVar.x0;
        o.A();
        vgbVar.f(false, true);
        vgbVar.d0(false);
        vgbVar.K0.b(false, true);
        ma9 ma9Var3 = vgbVar.P0;
        if (ma9Var3 != null) {
            ma9Var3.g(true);
        }
        if (!vgbVar.B0.i()) {
            vgbVar.L1 = o;
            bfb.a(i, o);
            vgbVar.M1 = false;
            int videoWidth = vgbVar.C0.getVideoWidth();
            int videoHeight = vgbVar.C0.getVideoHeight();
            if (videoWidth > 0 && videoHeight > 0) {
                ddb ddbVar = vgbVar.L1;
                ddbVar.k0 = videoWidth;
                ddbVar.l0 = videoHeight;
                ddbVar.z();
            }
            vgbVar.K(new tfb(vfbVar, (byte) 3), 0L);
            return;
        }
        vgbVar.H1 = null;
        o.P = 1.0f;
        if (vgbVar.B0.l(o)) {
            ddb a = ddb.a(vgbVar.B0.getLayout(), vgbVar.B0.getContent());
            vgbVar.L1 = a;
            bfb.a(i, a);
            vgbVar.M1 = false;
            int videoWidth2 = vgbVar.C0.getVideoWidth();
            int videoHeight2 = vgbVar.C0.getVideoHeight();
            if (videoWidth2 > 0 && videoHeight2 > 0) {
                ddb ddbVar2 = vgbVar.L1;
                ddbVar2.k0 = videoWidth2;
                ddbVar2.l0 = videoHeight2;
                ddbVar2.z();
            }
        }
        vgbVar.m0(true);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 12:
                u61 u61Var = (u61) obj2;
                fjb fjbVar = (fjb) obj;
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < fjbVar.a.size(); i++) {
                    ejb ejbVar = (ejb) fjbVar.a.get(i);
                    l8b l8bVar = new l8b();
                    l8bVar.a = ejbVar.a;
                    l8bVar.b = ejbVar.d;
                    l8bVar.c = ejbVar.e;
                    l8bVar.d = ejbVar.b;
                    l8bVar.e = ejbVar.c;
                    arrayList.add(l8bVar);
                }
                u61Var.a(arrayList);
                break;
            default:
                m8b m8bVar = (m8b) obj2;
                List list = (List) obj;
                if (list.size() <= 0) {
                    zd4.b("objimg: no objects");
                    break;
                } else {
                    int i2 = ((hp5) list.get(0)).c;
                    String[] strArr = p0f.a;
                    String str = null;
                    if (strArr == null) {
                        strArr = new String[]{"👥", "🔥", "📚", "🏔", "🧊", "🍱", null, "🚰", "🧸", "🗿", "🍔", "🚜", "🛷", "🐠", "🎪", null, "🪑", "🧔", "🌉", "🩰", "🐦", "🚣", "🏞", null, "🏭", "🎓", "🍶", "🌿", "🌸", "🛋", "😎", "🏗", "🎡", "🐠", "🤿", "🐶", "⛵", "🎨", "🏆", "🧗", "🏸", "🦁", "🚲", "🏟", null, "⛵", "🙂", "🏄", "🍟", "🌇", "🌭", "🩳", "🚌", "🐂", "🌌", "🐹", "🪨", "👥", "👗", "👣", null, "🐻", "🍽", "🗼", "🧱", "🗑", "👤", "🏄", "👙", "🎢", "🏕", "🎠", "🚽", "😆", "🎈", "🎤", "👗", "🚧", "📦", "🐠", "🧺", "🌼", "🛒", "🥊", "💍", "💎", "🎰", "🚗", "🪜", "💻", "🍳", "📽️", "🪑", "🖼", "🍷", "🚢", "🛳", "👥", "🧗", "🕳", "👔", "🛠", "🌊", "🤡", "🎉", "🚴", "☄️", "🎓", "🏟", "🎄", "⛪", "🕰", "👨", "🐄", "🌴", "🖥", "🥌", "🍲", "🐱", "🧃", "🍚", null, "👥", "🏙", null, "🧸", "🍪", "🟩", "🕎", "🧶", "🛹", "✂️", "💅", "🥤", "🍴", "📜", null, "👘", "🧸", "📱", "🚦", "❄️", "🇵🇷", "⛓", "💃", "🏜", "🎅", "🦃", "🤵", "👄", "🏜", "🦕", "👳\u200d♂️", "🔥", "🛏", "🥽", "🐉", "🛋", "🛷", "🧢", "📋", "🎩", "🍨", "🐎", "🧶", "👕", "🧣", "🏖", "⚽", "🖤", "🎧", "🏛", "🚘", "🛹", "🦢", "🍖", "🥅", "🧁", "🐕", "🚤", "🌳", "☕", "⚽", "🧸", "🍲", "🧍", "📖", "🍉", "🍜", "✨", "💼", "🌳", "🐕", "🌲", "🚩", "⛵", "🦶", "🧥", null, "🛏", null, "🛁", "🗻", "🤸\u200d♀️", "👂", "🌸", "🐚", "👵", "🏛", "👁️", "🛏", "⚖️", "🎒", "🐎", "✨", "🛸", "💇", "🧸", "👥", "🪟", "🌟", "🐱", "🐄", "🐞", "❄️", "💍", "🚪", "💎", "🧶", "🏺", "🧥", "❤️", "💪", "🏍", "💰", "🕌", "🍽", "💃", "🛶", "🏖", "🧾", "🏞", "🚨", "🐴", "🧥", "📯", "⌚", "🧱", "🤿", "👖", "🏊", "🎸", "🎭", "🤘", "🌕", "🧥", "💍", "📱", "🪖", "🍽", "🎉", "🌌", "📰", "🗞", null, "🎹", "🪴", "🛂", "🐧", "🐕", "🏰", "🏵", "🏇", "📝", "🎶", "⛵", "🍕", "🐾", "🧵", "🐦", "🛹", "🏄", "🏉", "💄", "🏞", "🏁", "🚣", "🛣", "🏃", "🛋", "🏠", "⭐", "🏅", "👟", "🚤", "🪐", "😴", "🤲", "🏊", "🏫", "🍣", "🛋", "🦸", "😎", "⛷", "🚢", "🎵", "📚", "🏙", "🌋", "📺", "🐎", "💉", "🚆", "🚪", "🥤", "🚗", "👜", "💡", "🎫", "🍷", "🍗", "🎡", "🏄", "💻", null, null, "🏡", "🎣", "❤️", "🌱", "☕", "🍞", "🏖", null, "🏛", "🚁", "⛰", "🦆", "🌱", "🐢", "🐊", "🎶", "👟", "🧶", "💍", "🎤", "🎡", "🏂", "🚤", "🧱", "🚀", "🏠", "🏖", "🌈", "🌿", "👨", "🌷", "👗", "🏞", "🐶", "🦸", "🌸", "🍽", "🔊", "⛪", "🏢", "✈️", "🐾", "🐂", "🪑", "🛕", "🦋", "👠", "🏃", "🪡", "🍳", "🏰", "🌌", "🐛", "🏎", null, "✈️", "🚣", "🧵", "🤵", "🎢", "🍲", "🥦", "🚲", "👖", "🪴", "🗄", "🎂", "💺", "✈️", null, "🌫", "🎆", "🚜", "🦭", "📚", "💇", "⚡", "🚐", "🐱", "🚗", "👖", "🌾", "🤿", "☔", "🛣", "⛵", "🐶", "🔳", "🍽", "👰", "💧", null, "🍴", "🚙", "👶", "👓", "🚗", "✈️", "✋", "🐎", "🏞", "🍽", "⚾", "🍷", "👰", "🌿", "🥧", "🎒", "🃏", "🦹", "🪖", "🛶", "🤳", "🛺", "🏚", "🏹", "🚀", null, "⛈", "⛑"};
                        p0f.a = strArr;
                    }
                    if (i2 >= 0 && i2 < strArr.length) {
                        str = strArr[i2];
                    }
                    m8bVar.d0 = str;
                    StringBuilder sb = new StringBuilder("objimg: detected #");
                    sb.append(((hp5) list.get(0)).c);
                    sb.append(" ");
                    sb.append(m8bVar.d0);
                    sb.append(" ");
                    nm9.r(((hp5) list.get(0)).a, sb);
                    yw3.g(m8bVar.d0);
                    break;
                }
                break;
        }
    }

    @Override // vpa
    public final /* synthetic */ void p(RecyclerView recyclerView) {
        nm9.d(recyclerView);
    }

    @Override // vv7
    public final f8d q0(View view, f8d f8dVar) {
        ohb ohbVar = (ohb) this.b;
        kt5 I0 = gl.I0(f8dVar, false);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ohbVar.w.getLayoutParams();
        marginLayoutParams.topMargin = ohbVar.c ? 0 : f8dVar.d();
        marginLayoutParams.bottomMargin = ohbVar.c ? f8dVar.a.f(2).d : f8dVar.a();
        marginLayoutParams.leftMargin = I0.a;
        marginLayoutParams.rightMargin = I0.c;
        chb chbVar = ohbVar.s;
        if (chbVar != null) {
            chbVar.requestLayout();
        }
        dhb dhbVar = ohbVar.w;
        if (dhbVar != null) {
            dhbVar.requestLayout();
        }
        return f8d.b;
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        int i2;
        int i3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 15:
                w9b w9bVar = (w9b) obj;
                w9bVar.e.presentFragment(new StickersActivity(w9bVar.d ? 1 : 0, null));
                hdVar.dismiss();
                break;
            case 16:
                gl.u1((x9b) obj);
                hdVar.dismiss();
                break;
            case 27:
                ThemeActivity themeActivity = ((otb) obj).a;
                boolean D0 = themeActivity.D0(gl.P1() ? 18 : 16);
                if (themeActivity.C0(17, true)) {
                    D0 = true;
                }
                if (D0) {
                    f0 f0Var = themeActivity.a;
                    i2 = themeActivity.textSizeRow;
                    f0Var.h(i2, new Object());
                    f0 f0Var2 = themeActivity.a;
                    i3 = themeActivity.bubbleRadiusRow;
                    f0Var2.h(i3, new Object());
                }
                if (themeActivity.c != null) {
                    dtb O0 = etb.O0("Blue");
                    dtb B0 = etb.B0();
                    SparseArray sparseArray = O0.b0;
                    byte b2 = etb.n;
                    ctb ctbVar = (ctb) sparseArray.get(b2);
                    if (ctbVar != null) {
                        zsb zsbVar = new zsb();
                        zsbVar.c = "d";
                        zsbVar.a = "Blue_99_wp.jpg";
                        zsbVar.b = "Blue_99_wp.jpg";
                        ctbVar.y = zsbVar;
                        O0.v(zsbVar);
                    }
                    if (O0 == B0) {
                        if (O0.Z == b2) {
                            etb.s1(true);
                            break;
                        } else {
                            etb.I1(B0, themeActivity.f == 1, b2, null);
                            themeActivity.a.g(themeActivity.r0);
                            break;
                        }
                    } else {
                        O0.u(b2);
                        etb.x1(O0, true, false, true, false, false);
                        themeActivity.c.H1(O0, null);
                        themeActivity.c.C0(0);
                        break;
                    }
                }
                break;
            default:
                uvb uvbVar = ((yub) obj).a;
                dtb dtbVar = uvbVar.g0;
                etb.j0(dtbVar, uvbVar.w, true);
                etb.o();
                etb.r1(false, false);
                or7.e().k(or7.w4, dtbVar, Boolean.valueOf(uvbVar.h0), null, -1);
                uvbVar.finishFragment();
                break;
        }
    }

    @Override // y94
    public final void v(int i, float f, float f2, z94 z94Var) {
        View view = ((zza) this.b).b;
        if (view instanceof rl1) {
            ((rl1) view).U();
        } else {
            view.invalidate();
        }
    }

    private final void m(ImageReceiver imageReceiver) {
    }

    private final void n(ImageReceiver imageReceiver) {
    }

    private final void j(int i, Drawable drawable) {
    }

    private final void l(int i, Drawable drawable) {
    }

    @Override // y94
    public final void D(float f, int i) {
    }
}
