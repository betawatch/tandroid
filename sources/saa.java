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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class saa implements ze9, keb, ki2, vl7, du5, re, htf, x7f, r25, vz2, kc4, b8f, mb8, lh0, OnSuccessListener, kkb, txa, CameraController.VideoTakeCallback, c08, nv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ saa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // du5
    public final void A(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        int s;
        xa7 xa7Var;
        pa9 x;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                xqa xqaVar = (xqa) obj;
                ImageReceiver imageReceiver2 = xqaVar.d;
                ImageReceiver imageReceiver3 = xqaVar.c;
                if (z && !z2 && (xa7Var = xqaVar.n) != null && xa7Var.D2() && imageReceiver3.m() != null) {
                    if (imageReceiver2.m() != null) {
                        imageReceiver2.m().recycle();
                    }
                    imageReceiver2.d0(Utilities.E(imageReceiver3.m(), false));
                }
                if (z && !z2 && xqaVar.A0 && imageReceiver3.m() != null) {
                    int K0 = nm.K0(imageReceiver3.m());
                    xqaVar.a = K0;
                    CheckBoxBase checkBoxBase = xqaVar.V;
                    if (checkBoxBase != null && checkBoxBase.x != (s = aje.s(K0, aje.q1(0.25f, -1)))) {
                        checkBoxBase.x = s;
                        checkBoxBase.b();
                        break;
                    }
                }
                break;
            default:
                xbb xbbVar = (xbb) obj;
                if (z && !z2 && (x = imageReceiver.x()) != null) {
                    xbbVar.q(x);
                    break;
                }
                break;
        }
    }

    @Override // kc4
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        View view = ((e3b) this.b).b;
        if (view instanceof om1) {
            ((om1) view).X();
        } else {
            view.invalidate();
        }
    }

    @Override // du5
    public final void J(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override // vl7
    public final void a(String str) {
        deb storiesController;
        uqa uqaVar = (uqa) ((ewf) this.b).e;
        storiesController = uqaVar.getStoriesController();
        storiesController.q(uqaVar.c1, str, new hoa(uqaVar, (byte) 1));
    }

    @Override // nv2
    public final void accept(Object obj) {
        ((bv5) this.b).c((m63) obj);
    }

    @Override // r25
    public final void b(Canvas canvas) {
        xwa xwaVar = (xwa) this.b;
        canvas.save();
        canvas.translate(xwaVar.a.getX(), xwaVar.a.getY());
        xwaVar.a.draw(canvas);
        canvas.restore();
    }

    @Override // keb
    public final void c(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                bca bcaVar = (bca) obj;
                if (bcaVar != null) {
                    bcaVar.c();
                    break;
                }
                break;
            default:
                wdb wdbVar = (wdb) obj;
                if (z) {
                    wdbVar.p(30, false);
                    break;
                }
                break;
        }
    }

    @Override // mb8
    public final void d(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 13:
                w7f w7fVar = (w7f) obj;
                if (i != 1) {
                    if (i != 3) {
                        w7fVar.a(Boolean.FALSE, null);
                        break;
                    }
                } else {
                    w7fVar.a(Boolean.TRUE, null);
                    break;
                }
                break;
            case 14:
                a15 a15Var = (a15) obj;
                if (i != 1) {
                    if (i != 3) {
                        a15Var.a(Boolean.FALSE, null);
                        break;
                    }
                } else {
                    a15Var.a(Boolean.TRUE, null);
                    break;
                }
                break;
            default:
                jg2 jg2Var = (jg2) obj;
                if (i != 1) {
                    if (i != 3) {
                        jg2Var.a(Boolean.FALSE, null);
                        break;
                    }
                } else {
                    jg2Var.a(Boolean.TRUE, null);
                    break;
                }
                break;
        }
    }

    @Override // ze9
    public final void e(float f, float f2, int i, View view) {
        waa waaVar = (waa) this.b;
        LinkedHashMap linkedHashMap = waaVar.f2;
        vaa vaaVar = waaVar.S1;
        HashSet hashSet = waaVar.Y1;
        if (view instanceof tfe) {
            linkedHashMap.clear();
            waaVar.Z0(true);
        } else if (view instanceof hba) {
            hba hbaVar = (hba) view;
            qzc user = hbaVar.getUser();
            tub chat = hbaVar.getChat();
            long j = user != null ? user.id : -chat.id;
            if (hashSet.contains(Long.valueOf(j))) {
                hashSet.remove(Long.valueOf(j));
            } else {
                hashSet.add(Long.valueOf(j));
                Long valueOf = Long.valueOf(j);
                if (user == null) {
                    user = chat;
                }
                linkedHashMap.put(valueOf, user);
            }
            if (hashSet.size() != 11 || waaVar.l2 != 1) {
                byte b = 2;
                if (hashSet.size() != mp0.g() + 1 || waaVar.l2 != 2) {
                    vaaVar.b(true, hashSet, new paa(waaVar, (byte) 1), null);
                    waaVar.e1(true, false);
                    if (chat != null && !pe2.t0(chat) && hashSet.contains(Long.valueOf(j))) {
                        Context context = waaVar.q1.getContext();
                        wie wieVar = waaVar.K0;
                        vx9 vx9Var = new vx9(waaVar, j, b);
                        paa paaVar = new paa(waaVar, (byte) 2);
                        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wieVar, context);
                        boolean V = pe2.V(chat);
                        String M0 = ki6.M0(V ? 2131753352 : 2131753350, null);
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.V = M0;
                        zeVar.X = ki6.M0(V ? 2131753351 : 2131753349, null);
                        alertDialog$Builder.j(ki6.M0(2131754479, "Add"), new n(atomicBoolean, paaVar, (byte) 19));
                        alertDialog$Builder.g(ki6.M0(2131752532, "Cancel"), new t6a((byte) 8));
                        alertDialog$Builder.i(new yg(atomicBoolean, vx9Var, (byte) 4));
                        alertDialog$Builder.o();
                    } else if (chat != null) {
                        waaVar.U0();
                    }
                }
            }
            hashSet.remove(Long.valueOf(j));
            waaVar.b1();
            return;
        }
        if (view instanceof yaa) {
            long hashCode = ((yaa) view).getCountry().default_name.hashCode();
            if (hashSet.contains(Long.valueOf(hashCode))) {
                hashSet.remove(Long.valueOf(hashCode));
            } else {
                hashSet.add(Long.valueOf(hashCode));
            }
            if (hashSet.size() == mp0.i() + 1 && waaVar.l2 == 3) {
                hashSet.remove(Long.valueOf(hashCode));
                waaVar.b1();
                return;
            }
            vaaVar.b(true, hashSet, new paa(waaVar, (byte) 3), waaVar.e2);
            if (TextUtils.isEmpty(waaVar.h2)) {
                waaVar.e1(true, false);
                return;
            }
            waaVar.h2 = null;
            vaaVar.setText("");
            waaVar.e1(false, false);
            waaVar.e1(true, true);
        }
    }

    @Override // htf
    public final void f(int i, int i2) {
        zua zuaVar = (zua) this.b;
        zuaVar.x = i;
        zuaVar.y = i2;
        wua wuaVar = zuaVar.P;
        if (wuaVar != null) {
            wuaVar.invalidate();
        }
    }

    @Override // ki2
    public final void g() {
        uma umaVar = (uma) this.b;
        float progress = 1.0f - (umaVar.d.getProgress() * 0.143f);
        cg0 cg0Var = umaVar.a;
        cg0Var.setScaleX(progress);
        cg0Var.setScaleY(progress);
        umaVar.invalidate();
    }

    @Override // x7f
    public final Object h(Integer num, Object obj) {
        return (CharSequence) ((tb) this.b).a((Integer) obj);
    }

    @Override // txa
    public final void i(pxa pxaVar, float f, float f2) {
        efb efbVar = (efb) this.b;
        if (efbVar.v.y) {
            return;
        }
        pxaVar.q = new dfb(efbVar, (byte) 2);
        float sqrt = (float) Math.sqrt(Math.pow(r0.getHeight(), 2.0d) + Math.pow(r0.getWidth(), 2.0d));
        ArrayList arrayList = efbVar.i;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((pxa) obj).j(f, f2, sqrt, false);
        }
    }

    @Override // b8f
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        e T;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 12:
                ((o5b) obj3).S((ArrayList) obj, (Integer) obj2, (Long) number, (ArrayList) serializable, (ArrayList) serializable2);
                break;
            case 16:
                p7b p7bVar = (p7b) obj3;
                d3f d3fVar = (d3f) obj;
                Object obj4 = d3fVar.H;
                if (!(obj4 instanceof TL_stars.StarsTransaction)) {
                    if ((obj4 instanceof TL_wallet.walletTransaction) && (T = LaunchActivity.T()) != null) {
                        T.presentFragment(new cof());
                        break;
                    }
                } else {
                    s7b.t1(p7bVar.getContext(), false, 0L, p7bVar.c, (TL_stars.StarsTransaction) d3fVar.H, p7bVar.b);
                    break;
                }
                break;
            default:
                ((fnb) obj3).i0((d3f) obj);
                break;
        }
    }

    @Override // kkb
    public final void k(float f, Canvas canvas, RectF rectF, boolean z) {
        Path path = (Path) this.b;
        if (z) {
            return;
        }
        path.rewind();
        float pow = (float) Math.pow(f, 2.0d);
        path.addCircle((rectF.right + nm.M(7.0f)) - (nm.M(14.0f) * pow), (rectF.bottom + nm.M(7.0f)) - (nm.M(14.0f) * pow), nm.M(11.0f), Path.Direction.CW);
        canvas.clipPath(path, Region.Op.DIFFERENCE);
    }

    @Override // vz2
    public final void l(long j) {
        ((q2b) this.b).g();
    }

    @Override // org.telegram.messenger.camera.CameraController.VideoTakeCallback
    public final void onFinishVideoRecording(String str, long j) {
        xib xibVar = (xib) this.b;
        xjb xjbVar = xibVar.a;
        de9 de9Var = xjbVar.S0;
        int i = xjbVar.c;
        if (de9Var != null) {
            de9Var.g(true);
        }
        if (xjbVar.q0()) {
            xjbVar.s.d();
        }
        if (xjbVar.K1 == null || xjbVar.F0 == null) {
            return;
        }
        xjbVar.U1 = false;
        xjbVar.V1 = false;
        wd1 wd1Var = xjbVar.G0;
        if (wd1Var != null) {
            wd1Var.g(false);
        }
        if (j <= 800) {
            xjbVar.f(false, true);
            xjbVar.d0(false);
            xjbVar.N0.b(false, true);
            de9 de9Var2 = xjbVar.S0;
            if (de9Var2 != null) {
                de9Var2.g(true);
            }
            try {
                xjbVar.K1.delete();
                xjbVar.K1 = null;
            } catch (Exception e) {
                tg4.g(e, true);
            }
            if (str != null) {
                try {
                    new File(str).delete();
                    return;
                } catch (Exception e2) {
                    tg4.g(e2, true);
                    return;
                }
            }
            return;
        }
        xjbVar.i0(false, true);
        kgb o = kgb.o(xjbVar.K1, str, j);
        o.J0 = xjbVar.z0;
        o.K0 = xjbVar.A0;
        o.A();
        xjbVar.f(false, true);
        xjbVar.d0(false);
        xjbVar.N0.b(false, true);
        de9 de9Var3 = xjbVar.S0;
        if (de9Var3 != null) {
            de9Var3.g(true);
        }
        if (!xjbVar.E0.i()) {
            xjbVar.O1 = o;
            fb1.a(i, o);
            xjbVar.P1 = false;
            int videoWidth = xjbVar.F0.getVideoWidth();
            int videoHeight = xjbVar.F0.getVideoHeight();
            if (videoWidth > 0 && videoHeight > 0) {
                kgb kgbVar = xjbVar.O1;
                kgbVar.k0 = videoWidth;
                kgbVar.l0 = videoHeight;
                kgbVar.z();
            }
            xjbVar.K(new vib(xibVar, (byte) 3), 0L);
            return;
        }
        xjbVar.K1 = null;
        o.P = 1.0f;
        if (xjbVar.E0.l(o)) {
            kgb a = kgb.a(xjbVar.E0.getLayout(), xjbVar.E0.getContent());
            xjbVar.O1 = a;
            fb1.a(i, a);
            xjbVar.P1 = false;
            int videoWidth2 = xjbVar.F0.getVideoWidth();
            int videoHeight2 = xjbVar.F0.getVideoHeight();
            if (videoWidth2 > 0 && videoHeight2 > 0) {
                kgb kgbVar2 = xjbVar.O1;
                kgbVar2.k0 = videoWidth2;
                kgbVar2.l0 = videoHeight2;
                kgbVar2.z();
            }
        }
        xjbVar.m0(true);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 18:
                a81 a81Var = (a81) obj2;
                hmb hmbVar = (hmb) obj;
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < hmbVar.a.size(); i++) {
                    gmb gmbVar = (gmb) hmbVar.a.get(i);
                    lbb lbbVar = new lbb();
                    lbbVar.a = gmbVar.a;
                    lbbVar.b = gmbVar.d;
                    lbbVar.c = gmbVar.e;
                    lbbVar.d = gmbVar.b;
                    lbbVar.e = gmbVar.c;
                    arrayList.add(lbbVar);
                }
                a81Var.a(arrayList);
                break;
            default:
                mbb mbbVar = (mbb) obj2;
                List list = (List) obj;
                if (list.size() <= 0) {
                    tg4.b("objimg: no objects");
                    break;
                } else {
                    int i2 = ((ys5) list.get(0)).c;
                    String[] strArr = pth.a;
                    String str = null;
                    if (strArr == null) {
                        strArr = new String[]{"👥", "🔥", "📚", "🏔", "🧊", "🍱", null, "🚰", "🧸", "🗿", "🍔", "🚜", "🛷", "🐠", "🎪", null, "🪑", "🧔", "🌉", "🩰", "🐦", "🚣", "🏞", null, "🏭", "🎓", "🍶", "🌿", "🌸", "🛋", "😎", "🏗", "🎡", "🐠", "🤿", "🐶", "⛵", "🎨", "🏆", "🧗", "🏸", "🦁", "🚲", "🏟", null, "⛵", "🙂", "🏄", "🍟", "🌇", "🌭", "🩳", "🚌", "🐂", "🌌", "🐹", "🪨", "👥", "👗", "👣", null, "🐻", "🍽", "🗼", "🧱", "🗑", "👤", "🏄", "👙", "🎢", "🏕", "🎠", "🚽", "😆", "🎈", "🎤", "👗", "🚧", "📦", "🐠", "🧺", "🌼", "🛒", "🥊", "💍", "💎", "🎰", "🚗", "🪜", "💻", "🍳", "📽️", "🪑", "🖼", "🍷", "🚢", "🛳", "👥", "🧗", "🕳", "👔", "🛠", "🌊", "🤡", "🎉", "🚴", "☄️", "🎓", "🏟", "🎄", "⛪", "🕰", "👨", "🐄", "🌴", "🖥", "🥌", "🍲", "🐱", "🧃", "🍚", null, "👥", "🏙", null, "🧸", "🍪", "🟩", "🕎", "🧶", "🛹", "✂️", "💅", "🥤", "🍴", "📜", null, "👘", "🧸", "📱", "🚦", "❄️", "🇵🇷", "⛓", "💃", "🏜", "🎅", "🦃", "🤵", "👄", "🏜", "🦕", "👳\u200d♂️", "🔥", "🛏", "🥽", "🐉", "🛋", "🛷", "🧢", "📋", "🎩", "🍨", "🐎", "🧶", "👕", "🧣", "🏖", "⚽", "🖤", "🎧", "🏛", "🚘", "🛹", "🦢", "🍖", "🥅", "🧁", "🐕", "🚤", "🌳", "☕", "⚽", "🧸", "🍲", "🧍", "📖", "🍉", "🍜", "✨", "💼", "🌳", "🐕", "🌲", "🚩", "⛵", "🦶", "🧥", null, "🛏", null, "🛁", "🗻", "🤸\u200d♀️", "👂", "🌸", "🐚", "👵", "🏛", "👁️", "🛏", "⚖️", "🎒", "🐎", "✨", "🛸", "💇", "🧸", "👥", "🪟", "🌟", "🐱", "🐄", "🐞", "❄️", "💍", "🚪", "💎", "🧶", "🏺", "🧥", "❤️", "💪", "🏍", "💰", "🕌", "🍽", "💃", "🛶", "🏖", "🧾", "🏞", "🚨", "🐴", "🧥", "📯", "⌚", "🧱", "🤿", "👖", "🏊", "🎸", "🎭", "🤘", "🌕", "🧥", "💍", "📱", "🪖", "🍽", "🎉", "🌌", "📰", "🗞", null, "🎹", "🪴", "🛂", "🐧", "🐕", "🏰", "🏵", "🏇", "📝", "🎶", "⛵", "🍕", "🐾", "🧵", "🐦", "🛹", "🏄", "🏉", "💄", "🏞", "🏁", "🚣", "🛣", "🏃", "🛋", "🏠", "⭐", "🏅", "👟", "🚤", "🪐", "😴", "🤲", "🏊", "🏫", "🍣", "🛋", "🦸", "😎", "⛷", "🚢", "🎵", "📚", "🏙", "🌋", "📺", "🐎", "💉", "🚆", "🚪", "🥤", "🚗", "👜", "💡", "🎫", "🍷", "🍗", "🎡", "🏄", "💻", null, null, "🏡", "🎣", "❤️", "🌱", "☕", "🍞", "🏖", null, "🏛", "🚁", "⛰", "🦆", "🌱", "🐢", "🐊", "🎶", "👟", "🧶", "💍", "🎤", "🎡", "🏂", "🚤", "🧱", "🚀", "🏠", "🏖", "🌈", "🌿", "👨", "🌷", "👗", "🏞", "🐶", "🦸", "🌸", "🍽", "🔊", "⛪", "🏢", "✈️", "🐾", "🐂", "🪑", "🛕", "🦋", "👠", "🏃", "🪡", "🍳", "🏰", "🌌", "🐛", "🏎", null, "✈️", "🚣", "🧵", "🤵", "🎢", "🍲", "🥦", "🚲", "👖", "🪴", "🗄", "🎂", "💺", "✈️", null, "🌫", "🎆", "🚜", "🦭", "📚", "💇", "⚡", "🚐", "🐱", "🚗", "👖", "🌾", "🤿", "☔", "🛣", "⛵", "🐶", "🔳", "🍽", "👰", "💧", null, "🍴", "🚙", "👶", "👓", "🚗", "✈️", "✋", "🐎", "🏞", "🍽", "⚾", "🍷", "👰", "🌿", "🥧", "🎒", "🃏", "🦹", "🪖", "🛶", "🤳", "🛺", "🏚", "🏹", "🚀", null, "⛈", "⛑"};
                        pth.a = strArr;
                    }
                    if (i2 >= 0 && i2 < strArr.length) {
                        str = strArr[i2];
                    }
                    mbbVar.g0 = str;
                    StringBuilder sb = new StringBuilder("objimg: detected #");
                    sb.append(((ys5) list.get(0)).c);
                    sb.append(" ");
                    sb.append(mbbVar.g0);
                    sb.append(" ");
                    g59.r(((ys5) list.get(0)).a, sb);
                    nz3.g(mbbVar.g0);
                    break;
                }
                break;
        }
    }

    @Override // du5
    public final void p(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override // c08
    public final g0g q1(View view, g0g g0gVar) {
        qkb qkbVar = (qkb) this.b;
        dx5 J0 = nm.J0(g0gVar, false);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) qkbVar.w.getLayoutParams();
        marginLayoutParams.topMargin = qkbVar.c ? 0 : g0gVar.d();
        marginLayoutParams.bottomMargin = qkbVar.c ? g0gVar.a.f(2).d : g0gVar.a();
        marginLayoutParams.leftMargin = J0.a;
        marginLayoutParams.rightMargin = J0.c;
        ekb ekbVar = qkbVar.s;
        if (ekbVar != null) {
            ekbVar.requestLayout();
        }
        fkb fkbVar = qkbVar.w;
        if (fkbVar != null) {
            fkbVar.requestLayout();
        }
        return g0g.b;
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                ((ysa) obj).getMessagesController().Q3(1);
                break;
            case 21:
                ucb ucbVar = (ucb) obj;
                ucbVar.e.presentFragment(new StickersActivity(ucbVar.d ? 1 : 0, null));
                zeVar.dismiss();
                break;
            default:
                nm.x1((vcb) obj);
                zeVar.dismiss();
                break;
        }
    }

    @Override // ze9
    public final boolean z(View view) {
        return false;
    }

    private final void o(ImageReceiver imageReceiver) {
    }

    private final void q(ImageReceiver imageReceiver) {
    }

    private final void m(int i, Drawable drawable) {
    }

    private final void n(int i, Drawable drawable) {
    }

    @Override // kc4
    public final void a0(float f, int i) {
    }

    @Override // ze9
    public final void r(View view, float f, float f2) {
    }
}
