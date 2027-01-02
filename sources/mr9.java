// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.google.android.gms.tasks.OnSuccessListener;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.StickersActivity;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpTransceiver;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class mr9 implements NativeLifecycleLock.NativeDisposer, q79, xj3, vu7, ob9, p79, v3b, dg2, fg7, zo5, te, t4g, rjf, hy4, ix2, s84, vjf, b68, eh0, OnSuccessListener, p9b {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mr9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // p79
    public final boolean H(View view) {
        return false;
    }

    @Override // xj3
    public final boolean I() {
        return false;
    }

    @Override // s84
    public final void K(int i, float f, float f2, t84 t84Var) {
        View view = ((dta) this.b).b;
        if (view instanceof pl1) {
            ((pl1) view).U();
        } else {
            view.invalidate();
        }
    }

    @Override // zo5
    public final void P0(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override // fg7
    public final void a(String str) {
        o3b storiesController;
        yga ygaVar = (yga) ((f8a) this.b).d;
        storiesController = ygaVar.getStoriesController();
        storiesController.q(ygaVar.c1, str, new xea(ygaVar, (byte) 1));
    }

    @Override // hy4
    public final void b(Canvas canvas) {
        ena enaVar = (ena) this.b;
        canvas.save();
        canvas.translate(enaVar.a.getX(), enaVar.a.getY());
        enaVar.a.draw(canvas);
        canvas.restore();
    }

    @Override // zo5
    public final void b0(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override // b68
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 20:
                rw4 rw4Var = (rw4) obj;
                if (i != 1) {
                    if (i != 3) {
                        rw4Var.a(Boolean.FALSE, null);
                        break;
                    }
                } else {
                    rw4Var.a(Boolean.TRUE, null);
                    break;
                }
                break;
            default:
                de2 de2Var = (de2) obj;
                if (i != 1) {
                    if (i != 3) {
                        de2Var.a(Boolean.FALSE, null);
                        break;
                    }
                } else {
                    de2Var.a(Boolean.TRUE, null);
                    break;
                }
                break;
        }
    }

    @Override // dg2
    public final void d() {
        oda odaVar = (oda) this.b;
        float progress = 1.0f - (odaVar.d.getProgress() * 0.143f);
        vf0 vf0Var = odaVar.a;
        vf0Var.setScaleX(progress);
        vf0Var.setScaleY(progress);
        odaVar.invalidate();
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        ((RtpTransceiver) this.b).lambda$dispose$10(j);
    }

    @Override // t4g
    public final void e(int i, int i2) {
        gla glaVar = (gla) this.b;
        glaVar.x = i;
        glaVar.y = i2;
        dla dlaVar = glaVar.P;
        if (dlaVar != null) {
            dlaVar.invalidate();
        }
    }

    @Override // q79
    public final boolean f(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                rv9 rv9Var = (rv9) obj;
                xc xcVar = rv9Var.c;
                n57 E = xcVar.E(i);
                rv9 rv9Var2 = (rv9) xcVar.d;
                if (E == null) {
                    return false;
                }
                if (!rv9Var.M.r()) {
                    rv9Var.M.f();
                    xcVar.m(0, rv9Var2.r);
                }
                if (rv9Var.M.r()) {
                    rv9Var.M.h(E, view, 0);
                    if (!rv9Var.M.r()) {
                        xcVar.m(0, rv9Var2.r);
                    }
                    jh4 jh4Var = rv9Var.N;
                    int j1 = E.j1();
                    jh4Var.a = n57.E0(E.k);
                    jh4Var.b = j1;
                }
                return true;
            default:
                return ((v1a) obj).V0(i, view);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x011f  */
    @Override // p79
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(float f, float f2, int i, View view) {
        long j;
        e2a e2aVar = (e2a) this.b;
        LinkedHashMap linkedHashMap = e2aVar.f2;
        d2a d2aVar = e2aVar.S1;
        HashSet hashSet = e2aVar.Y1;
        byte b = 3;
        if (view instanceof wre) {
            linkedHashMap.clear();
            e2aVar.Z0(true);
        } else if (view instanceof p2a) {
            p2a p2aVar = (p2a) view;
            w8d user = p2aVar.getUser();
            jlb chat = p2aVar.getChat();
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
            if (hashSet.size() != 11 || e2aVar.l2 != 1) {
                j = 1;
                if (hashSet.size() != cp0.g() + 1 || e2aVar.l2 != 2) {
                    d2aVar.b(true, hashSet, new z1a(e2aVar, (byte) 1), null);
                    e2aVar.e1(true, false);
                    if (chat != null && !lc2.t0(chat) && hashSet.contains(Long.valueOf(j2))) {
                        Context context = e2aVar.q1.getContext();
                        ave aveVar = e2aVar.K0;
                        po9 po9Var = new po9(e2aVar, j2, b);
                        z1a z1aVar = new z1a(e2aVar, (byte) 2);
                        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aveVar, context);
                        boolean V = lc2.V(chat);
                        String M0 = md6.M0(V ? 2131753352 : 2131753350, null);
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.V = M0;
                        bfVar.X = md6.M0(V ? 2131753351 : 2131753349, null);
                        alertDialog$Builder.j(md6.M0(2131754479, "Add"), new n(atomicBoolean, z1aVar, (byte) 19));
                        alertDialog$Builder.g(md6.M0(2131752532, "Cancel"), new d7a((byte) 7));
                        alertDialog$Builder.i(new ch(atomicBoolean, po9Var, (byte) 4));
                        alertDialog$Builder.o();
                    } else if (chat != null) {
                        e2aVar.U0();
                    }
                    if (view instanceof g2a) {
                        return;
                    }
                    long hashCode = ((g2a) view).getCountry().default_name.hashCode();
                    if (hashSet.contains(Long.valueOf(hashCode))) {
                        hashSet.remove(Long.valueOf(hashCode));
                    } else {
                        hashSet.add(Long.valueOf(hashCode));
                    }
                    if (hashSet.size() == cp0.i() + j && e2aVar.l2 == 3) {
                        hashSet.remove(Long.valueOf(hashCode));
                        e2aVar.b1();
                        return;
                    }
                    d2aVar.b(true, hashSet, new z1a(e2aVar, (byte) 3), e2aVar.e2);
                    if (TextUtils.isEmpty(e2aVar.h2)) {
                        e2aVar.e1(true, false);
                        return;
                    }
                    e2aVar.h2 = null;
                    d2aVar.setText("");
                    e2aVar.e1(false, false);
                    e2aVar.e1(true, true);
                    return;
                }
            }
            hashSet.remove(Long.valueOf(j2));
            e2aVar.b1();
            return;
        }
        j = 1;
        if (view instanceof g2a) {
        }
    }

    @Override // rjf
    public final Object h(Integer num, Object obj) {
        return (CharSequence) ((vb) this.b).a((Integer) obj);
    }

    @Override // p9b
    public final void i(float f, Canvas canvas, RectF rectF, boolean z) {
        Path path = (Path) this.b;
        if (z) {
            return;
        }
        path.rewind();
        float pow = (float) Math.pow(f, 2.0d);
        path.addCircle((rectF.right + pm.M(7.0f)) - (pm.M(14.0f) * pow), (rectF.bottom + pm.M(7.0f)) - (pm.M(14.0f) * pow), pm.M(11.0f), Path.Direction.CW);
        canvas.clipPath(path, Region.Op.DIFFERENCE);
    }

    @Override // v3b
    public final void j(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                h3a h3aVar = (h3a) obj;
                if (h3aVar != null) {
                    h3aVar.c();
                    break;
                }
                break;
            default:
                g3b g3bVar = (g3b) obj;
                if (z) {
                    g3bVar.p(30, false);
                    break;
                }
                break;
        }
    }

    @Override // vjf
    public final void l(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        e T;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 19:
                ((nva) obj3).S((ArrayList) obj, (Integer) obj2, (Long) number, (ArrayList) serializable, (ArrayList) serializable2);
                break;
            default:
                lxa lxaVar = (lxa) obj3;
                zef zefVar = (zef) obj;
                Object obj4 = zefVar.H;
                if (!(obj4 instanceof nyc)) {
                    if ((obj4 instanceof TL_wallet.walletTransaction) && (T = LaunchActivity.T()) != null) {
                        T.presentFragment(new szf());
                        break;
                    }
                } else {
                    oxa.t1(lxaVar.getContext(), false, 0L, lxaVar.c, (nyc) zefVar.H, lxaVar.b);
                    break;
                }
                break;
        }
    }

    @Override // ix2
    public final void m(long j) {
        ((qsa) this.b).g();
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 24:
                j71 j71Var = (j71) obj2;
                wbb wbbVar = (wbb) obj;
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < wbbVar.a.size(); i++) {
                    vbb vbbVar = (vbb) wbbVar.a.get(i);
                    d1b d1bVar = new d1b();
                    d1bVar.a = vbbVar.a;
                    d1bVar.b = vbbVar.d;
                    d1bVar.c = vbbVar.e;
                    d1bVar.d = vbbVar.b;
                    d1bVar.e = vbbVar.c;
                    arrayList.add(d1bVar);
                }
                j71Var.a(arrayList);
                break;
            default:
                e1b e1bVar = (e1b) obj2;
                List list = (List) obj;
                if (list.size() <= 0) {
                    xc4.b("objimg: no objects");
                    break;
                } else {
                    int i2 = ((vn5) list.get(0)).c;
                    String[] strArr = x5i.a;
                    String str = null;
                    if (strArr == null) {
                        strArr = new String[]{"👥", "🔥", "📚", "🏔", "🧊", "🍱", null, "🚰", "🧸", "🗿", "🍔", "🚜", "🛷", "🐠", "🎪", null, "🪑", "🧔", "🌉", "🩰", "🐦", "🚣", "🏞", null, "🏭", "🎓", "🍶", "🌿", "🌸", "🛋", "😎", "🏗", "🎡", "🐠", "🤿", "🐶", "⛵", "🎨", "🏆", "🧗", "🏸", "🦁", "🚲", "🏟", null, "⛵", "🙂", "🏄", "🍟", "🌇", "🌭", "🩳", "🚌", "🐂", "🌌", "🐹", "🪨", "👥", "👗", "👣", null, "🐻", "🍽", "🗼", "🧱", "🗑", "👤", "🏄", "👙", "🎢", "🏕", "🎠", "🚽", "😆", "🎈", "🎤", "👗", "🚧", "📦", "🐠", "🧺", "🌼", "🛒", "🥊", "💍", "💎", "🎰", "🚗", "🪜", "💻", "🍳", "📽️", "🪑", "🖼", "🍷", "🚢", "🛳", "👥", "🧗", "🕳", "👔", "🛠", "🌊", "🤡", "🎉", "🚴", "☄️", "🎓", "🏟", "🎄", "⛪", "🕰", "👨", "🐄", "🌴", "🖥", "🥌", "🍲", "🐱", "🧃", "🍚", null, "👥", "🏙", null, "🧸", "🍪", "🟩", "🕎", "🧶", "🛹", "✂️", "💅", "🥤", "🍴", "📜", null, "👘", "🧸", "📱", "🚦", "❄️", "🇵🇷", "⛓", "💃", "🏜", "🎅", "🦃", "🤵", "👄", "🏜", "🦕", "👳\u200d♂️", "🔥", "🛏", "🥽", "🐉", "🛋", "🛷", "🧢", "📋", "🎩", "🍨", "🐎", "🧶", "👕", "🧣", "🏖", "⚽", "🖤", "🎧", "🏛", "🚘", "🛹", "🦢", "🍖", "🥅", "🧁", "🐕", "🚤", "🌳", "☕", "⚽", "🧸", "🍲", "🧍", "📖", "🍉", "🍜", "✨", "💼", "🌳", "🐕", "🌲", "🚩", "⛵", "🦶", "🧥", null, "🛏", null, "🛁", "🗻", "🤸\u200d♀️", "👂", "🌸", "🐚", "👵", "🏛", "👁️", "🛏", "⚖️", "🎒", "🐎", "✨", "🛸", "💇", "🧸", "👥", "🪟", "🌟", "🐱", "🐄", "🐞", "❄️", "💍", "🚪", "💎", "🧶", "🏺", "🧥", "❤️", "💪", "🏍", "💰", "🕌", "🍽", "💃", "🛶", "🏖", "🧾", "🏞", "🚨", "🐴", "🧥", "📯", "⌚", "🧱", "🤿", "👖", "🏊", "🎸", "🎭", "🤘", "🌕", "🧥", "💍", "📱", "🪖", "🍽", "🎉", "🌌", "📰", "🗞", null, "🎹", "🪴", "🛂", "🐧", "🐕", "🏰", "🏵", "🏇", "📝", "🎶", "⛵", "🍕", "🐾", "🧵", "🐦", "🛹", "🏄", "🏉", "💄", "🏞", "🏁", "🚣", "🛣", "🏃", "🛋", "🏠", "⭐", "🏅", "👟", "🚤", "🪐", "😴", "🤲", "🏊", "🏫", "🍣", "🛋", "🦸", "😎", "⛷", "🚢", "🎵", "📚", "🏙", "🌋", "📺", "🐎", "💉", "🚆", "🚪", "🥤", "🚗", "👜", "💡", "🎫", "🍷", "🍗", "🎡", "🏄", "💻", null, null, "🏡", "🎣", "❤️", "🌱", "☕", "🍞", "🏖", null, "🏛", "🚁", "⛰", "🦆", "🌱", "🐢", "🐊", "🎶", "👟", "🧶", "💍", "🎤", "🎡", "🏂", "🚤", "🧱", "🚀", "🏠", "🏖", "🌈", "🌿", "👨", "🌷", "👗", "🏞", "🐶", "🦸", "🌸", "🍽", "🔊", "⛪", "🏢", "✈️", "🐾", "🐂", "🪑", "🛕", "🦋", "👠", "🏃", "🪡", "🍳", "🏰", "🌌", "🐛", "🏎", null, "✈️", "🚣", "🧵", "🤵", "🎢", "🍲", "🥦", "🚲", "👖", "🪴", "🗄", "🎂", "💺", "✈️", null, "🌫", "🎆", "🚜", "🦭", "📚", "💇", "⚡", "🚐", "🐱", "🚗", "👖", "🌾", "🤿", "☔", "🛣", "⛵", "🐶", "🔳", "🍽", "👰", "💧", null, "🍴", "🚙", "👶", "👓", "🚗", "✈️", "✋", "🐎", "🏞", "🍽", "⚾", "🍷", "👰", "🌿", "🥧", "🎒", "🃏", "🦹", "🪖", "🛶", "🤳", "🛺", "🏚", "🏹", "🚀", null, "⛈", "⛑"};
                        x5i.a = strArr;
                    }
                    if (i2 >= 0 && i2 < strArr.length) {
                        str = strArr[i2];
                    }
                    e1bVar.g0 = str;
                    StringBuilder sb = new StringBuilder("objimg: detected #");
                    sb.append(((vn5) list.get(0)).c);
                    sb.append(" ");
                    sb.append(e1bVar.g0);
                    sb.append(" ");
                    s98.q(((vn5) list.get(0)).a, sb);
                    lw3.g(e1bVar.g0);
                    break;
                }
                break;
        }
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 12:
                ((eja) obj).getMessagesController().O3(1);
                break;
            case 27:
                j2b j2bVar = (j2b) obj;
                j2bVar.e.presentFragment(new StickersActivity(j2bVar.d ? 1 : 0, null));
                bfVar.dismiss();
                break;
            default:
                pm.x1((yc) obj);
                bfVar.dismiss();
                break;
        }
    }

    @Override // vu7
    public final mbg r2(View view, mbg mbgVar) {
        ey9 ey9Var = (ey9) this.b;
        wr5 J0 = pm.J0(mbgVar, false);
        ey9Var.setPadding(J0.a, J0.b, J0.c, J0.d);
        return mbg.b;
    }

    @Override // xj3
    public final boolean s(dk3 dk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, n6f n6fVar) {
        mj3 mj3Var = (mj3) this.b;
        int i3 = mj3Var.N0;
        ArrayList arrayList2 = new ArrayList();
        HashMap hashMap = mj3Var.F0;
        Iterator it = hashMap.keySet().iterator();
        while (it.hasNext()) {
            arrayList2.add((n57) hashMap.get((jh4) it.next()));
        }
        hashMap.clear();
        mj3Var.R(false);
        boolean z3 = true;
        if (arrayList.size() > 1 || ((gg7) arrayList.get(0)).a == yhf.h(l5.a(i3).a).e() || charSequence != null) {
            int i4 = 0;
            while (i4 < arrayList.size()) {
                long j = ((gg7) arrayList.get(i4)).a;
                if (charSequence != null) {
                    u6a.B(l5.a(i3).a).q0(s6a.f(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                }
                u6a.B(l5.a(i3).a).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                i4++;
                z3 = z3;
            }
            boolean z4 = z3;
            dk3Var.finishFragment();
            return z4;
        }
        long j2 = ((gg7) arrayList.get(0)).a;
        Bundle m = sr2.m("scrollToTopOnResume", true);
        if (pth.B(j2)) {
            m.putInt("enc_id", (int) (j2 & 4294967295L));
        } else {
            if (pth.D(j2)) {
                m.putLong("user_id", j2);
            } else {
                m.putLong("chat_id", -j2);
            }
            if (!rd7.w1(l5.a(i3).a).C(m, dk3Var, null, null)) {
                return true;
            }
        }
        ku1 ku1Var = new ku1(m);
        dk3Var.presentFragment(ku1Var, true);
        ku1Var.tc(arrayList2);
        return true;
    }

    @Override // ob9
    public final void t(long j, r18 r18Var) {
        p7h.a(j, r18Var, ((gz9) this.b).c);
    }

    @Override // xj3
    public final boolean w(dk3 dk3Var) {
        return false;
    }

    @Override // zo5
    public final void y0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        int s;
        n57 n57Var;
        n39 x;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                bha bhaVar = (bha) obj;
                ImageReceiver imageReceiver2 = bhaVar.d;
                ImageReceiver imageReceiver3 = bhaVar.c;
                if (z && !z2 && (n57Var = bhaVar.n) != null && n57Var.E2() && imageReceiver3.m() != null) {
                    if (imageReceiver2.m() != null) {
                        imageReceiver2.m().recycle();
                    }
                    imageReceiver2.d0(Utilities.E(imageReceiver3.m(), false));
                }
                if (z && !z2 && bhaVar.A0 && imageReceiver3.m() != null) {
                    int K0 = pm.K0(imageReceiver3.m());
                    bhaVar.a = K0;
                    CheckBoxBase checkBoxBase = bhaVar.V;
                    if (checkBoxBase != null && checkBoxBase.x != (s = eve.s(K0, eve.q1(0.25f, -1)))) {
                        checkBoxBase.x = s;
                        checkBoxBase.b();
                        break;
                    }
                }
                break;
            default:
                p1b p1bVar = (p1b) obj;
                if (z && !z2 && (x = imageReceiver.x()) != null) {
                    p1bVar.q(x);
                    break;
                }
                break;
        }
    }

    private final void o(ImageReceiver imageReceiver) {
    }

    private final void p(ImageReceiver imageReceiver) {
    }

    private final void k(int i, Drawable drawable) {
    }

    private final void n(int i, Drawable drawable) {
    }

    @Override // s84
    public final void f0(float f, int i) {
    }

    @Override // p79
    public final void q(View view, float f, float f2) {
    }
}
