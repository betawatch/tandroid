// default package

import android.app.Activity;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Layout;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicPlayerService;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.webrtc.MediaSource;
import org.webrtc.MediaStream;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class as6 implements ve, zf4, ks4, tqb, la7, ey2, dc7, ac7, NativeLifecycleLock.NativeDisposer, fn9, bl, wv7, wx6, cge, rz5, oca, ybe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ as6(wqa wqaVar) {
        this.a = (byte) 7;
        Bundle bundle = Bundle.EMPTY;
        this.b = wqaVar;
    }

    @Override // bl
    public final void D(int i, int i2, boolean z) {
        vj7 vj7Var = (vj7) this.b;
        if (z) {
            long j = i;
            if (vj7Var.v1 != j) {
                vj7Var.v1 = j;
                vj7Var.p1.setText(vj7.B0(j));
            }
            vj7Var.A0(true);
        }
    }

    @Override // oca
    public final dv6 F() {
        return null;
    }

    @Override // oca
    public final dv6 H() {
        return null;
    }

    @Override // oca
    public final boolean J(int i) {
        return true;
    }

    @Override // zf4
    public final void P(int i, float f, float f2, ag4 ag4Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                lw6 lw6Var = (lw6) obj;
                lw6Var.setScaleX(an.V1(1.0f, 1.019f, f));
                lw6Var.setScaleY(an.V1(1.0f, 1.019f, f));
                break;
            default:
                ((jz6) obj).k0();
                break;
        }
    }

    @Override // ybe
    public final void a() {
        rtb rtbVar = (rtb) this.b;
        TextView textView = rtbVar.U0;
        boolean a = rtbVar.h0.a();
        ImageView imageView = rtbVar.R0;
        imageView.animate().cancel();
        imageView.animate().alpha(a ? 1.0f : 0.6f).translationY(0.0f).setDuration(150L).start();
        imageView.setClickable(a);
        textView.animate().cancel();
        textView.animate().alpha(a ? 1.0f : 0.6f).translationY(0.0f).setDuration(150L).start();
        textView.setClickable(a);
    }

    @Override // ey2
    public final void accept(Object obj) {
        ((kw8) obj).a((jv8) this.b);
    }

    @Override // wv7
    public final void b(Canvas canvas) {
        ((Layout) this.b).draw(canvas);
    }

    @Override // wx6
    public final Object c(Object obj, Object obj2) {
        return wyg.b((List) ((Collection) obj2), new sx6(((jw7) this.b).f, obj));
    }

    @Override // la7
    public final void d(k97 k97Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                Bundle bundle = Bundle.EMPTY;
                k97Var.a(i, (wqa) obj);
                break;
            default:
                k97Var.f(i, (vv8) obj);
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 13:
                ((MediaSource) obj).lambda$dispose$2(j);
                break;
            default:
                ((MediaStream) obj).lambda$dispose$10(j);
                break;
        }
    }

    @Override // fn9
    public final boolean e(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 15:
                final sj7 sj7Var = (sj7) obj;
                if (i >= sj7Var.M && i < sj7Var.N) {
                    try {
                        view.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    final hh7 hh7Var = (hh7) sj7Var.y.get(i - sj7Var.M);
                    final long E0 = hh7.E0(hh7Var.k);
                    final boolean D = cm3.D(E0);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, sj7Var.getResourceProvider(), sj7Var.getParentActivity());
                    if (hh7Var.I4()) {
                        arrayList.add(oo6.M0(D ? 2131747351 : 2131747376, null));
                        arrayList3.add(Integer.valueOf(D ? R.drawable.msg_openprofile : R.drawable.msg_channel));
                    } else {
                        w50.t(null, 2131742996, arrayList, R.drawable.msg_msgbubble3, arrayList3);
                    }
                    arrayList2.add(0);
                    CharSequence[] charSequenceArr = (CharSequence[]) arrayList.toArray(new CharSequence[arrayList2.size()]);
                    Typeface typeface = an.a;
                    int size = arrayList3.size();
                    int[] iArr = new int[size];
                    for (int i2 = 0; i2 < size; i2++) {
                        iArr[i2] = ((Integer) arrayList3.get(i2)).intValue();
                    }
                    DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: lj7
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i3) {
                            hh7 hh7Var2 = hh7Var;
                            boolean I4 = hh7Var2.I4();
                            e eVar = sj7.this;
                            boolean z = D;
                            long j = E0;
                            if (I4) {
                                eVar.presentFragment(z ? ProfileActivity.m3(j) : qx1.ra(j));
                                return;
                            }
                            Bundle bundle = new Bundle();
                            if (z) {
                                bundle.putLong("user_id", j);
                            } else {
                                bundle.putLong("chat_id", -j);
                            }
                            bundle.putInt("message_id", hh7Var2.i1());
                            bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                            if (eVar.getMessagesController().C(bundle, eVar, null, null)) {
                                eVar.presentFragment(new qx1(bundle));
                            }
                        }
                    };
                    df dfVar = alertDialog$Builder.a;
                    dfVar.T = charSequenceArr;
                    dfVar.U = iArr;
                    dfVar.Q = onClickListener;
                    sj7Var.showDialog(dfVar);
                    break;
                }
                break;
            default:
                h58 h58Var = (h58) obj;
                if (view instanceof g58) {
                    g58 g58Var = (g58) view;
                    h58Var.k0(g58Var.e);
                    g58Var.performHapticFeedback(0);
                    break;
                }
                break;
        }
        return false;
    }

    @Override // zf4
    public final void e0(float f, int i) {
        byte b = this.a;
    }

    @Override // ac7
    public final void f(kw8 kw8Var, l97 l97Var) {
        ((ey2) this.b).accept(kw8Var);
    }

    @Override // ks4
    public final void h(float f) {
        g07 g07Var = (g07) this.b;
        aje ajeVar = g07Var.i1.b;
        if (ajeVar.f != f) {
            ajeVar.f = f;
            ajeVar.c(false);
        }
        g07Var.G0(g07Var.g0);
    }

    @Override // tqb
    public final Bitmap i(BitmapFactory.Options options) {
        f17 f17Var = (f17) this.b;
        String str = f17Var.i;
        if (str == null) {
            str = f17Var.I;
        }
        return BitmapFactory.decodeFile(str, options);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // cge
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        int i;
        byte b = this.a;
        final byte b2 = 1;
        Object[] objArr = 0;
        Object obj3 = this.b;
        switch (b) {
            case 19:
                itb itbVar = (itb) obj3;
                zae zaeVar = (zae) obj;
                int i2 = zaeVar.d;
                vqb vqbVar = (vqb) zaeVar.H;
                itbVar.d(false, true);
                nub nubVar = itbVar.S;
                if (vqbVar != nubVar.O1 && !nubVar.b2) {
                    nubVar.h1.setSelected(i2);
                    nubVar.b2 = true;
                    jr7 jr7Var = new jr7((Object) nubVar, i2, (byte) 27);
                    rtb rtbVar = nubVar.z1;
                    vqb vqbVar2 = nubVar.O1;
                    if (rtbVar != null && vqbVar2 != null) {
                        if (rtbVar.l0()) {
                            vqbVar2.f();
                            Utilities.g.b(new hna(nubVar, rtbVar, vqbVar2.i0, vqbVar2.j0, vqbVar2, rtbVar.s0.getPainting().E, rtbVar.l0(), jr7Var, (byte) 2));
                            break;
                        } else {
                            jr7Var.run();
                            break;
                        }
                    } else {
                        jr7Var.run();
                        break;
                    }
                }
                break;
            case 27:
                j98 j98Var = (j98) obj3;
                zae zaeVar2 = (zae) obj;
                View view = (View) obj2;
                float floatValue = ((Float) serializable).floatValue();
                int i3 = zaeVar2.d;
                if (i3 == -1) {
                    boolean z = !j98Var.d;
                    j98Var.d = z;
                    ((cnd) view).setChecked(z);
                    j98Var.a.j3.O(true);
                    j98Var.i0(true);
                    break;
                } else if (i3 == -2) {
                    nvd nvdVar = new nvd(null);
                    nvdVar.n = j98Var.n;
                    nvdVar.c = new de5((Object) j98Var, (Object) view, (byte) 19);
                    j98Var.presentFragment(nvdVar);
                    break;
                } else if (zaeVar2.a == 5 && i3 >= 0 && i3 < j98Var.f.length) {
                    if (!oo6.a0 ? floatValue < view.getMeasuredWidth() - an.M(76.0f) : floatValue > an.M(76.0f)) {
                        byte b3 = 7;
                        int i4 = (zaeVar2.d + 6) % 7;
                        int i5 = 0;
                        for (int i6 = 0; i6 < j98Var.f[i4].size(); i6++) {
                            if (((i98) j98Var.f[i4].get(i6)).b > i5) {
                                i5 = ((i98) j98Var.f[i4].get(i6)).b;
                            }
                        }
                        int max = Math.max(0, i5 - 1439);
                        int i7 = (zaeVar2.d + 1) % 7;
                        int i8 = 1440;
                        for (int i9 = 0; i9 < j98Var.f[i7].size(); i9++) {
                            if (((i98) j98Var.f[i7].get(i9)).a < i8) {
                                i8 = ((i98) j98Var.f[i7].get(i9)).a;
                            }
                        }
                        int i10 = i8 + 1439;
                        CharSequence charSequence = zaeVar2.m;
                        ArrayList arrayList = j98Var.f[zaeVar2.d];
                        int i11 = 0;
                        for (int i12 = 0; i12 < 7; i12++) {
                            ArrayList arrayList2 = j98Var.f[i12];
                            if (arrayList2 != null) {
                                i11 = Math.max(1, arrayList2.size()) + i11;
                            }
                        }
                        l98 l98Var = new l98(charSequence, arrayList, max, i10, 28 - i11);
                        l98Var.f = new e28(j98Var, b3);
                        l98Var.h = new n18(j98Var, zaeVar2, (byte) 12);
                        j98Var.presentFragment(l98Var);
                        break;
                    } else {
                        if (j98Var.f[zaeVar2.d].isEmpty()) {
                            ((b48) view).setChecked(true);
                            j98Var.f[zaeVar2.d].add(new i98(0, 1439));
                            j98Var.h0(zaeVar2.d);
                        } else {
                            j98Var.f[zaeVar2.d].clear();
                            ((b48) view).setChecked(false);
                        }
                        ((b48) view).setValue(j98.l0(j98Var.f[zaeVar2.d]));
                        j98Var.i0(true);
                        break;
                    }
                }
                break;
            default:
                final l98 l98Var2 = (l98) obj3;
                zae zaeVar3 = (zae) obj;
                final View view2 = (View) obj2;
                int i13 = l98Var2.c;
                int i14 = l98Var2.d;
                ArrayList arrayList3 = l98Var2.b;
                int i15 = zaeVar3.d;
                if (i15 == -1) {
                    l98Var2.r = !l98Var2.r;
                    arrayList3.clear();
                    if (l98Var2.r) {
                        arrayList3.add(new i98(0, 1439));
                    }
                    cnd cndVar = (cnd) view2;
                    boolean z2 = l98Var2.r;
                    zaeVar3.e = z2;
                    cndVar.setChecked(z2);
                    boolean z3 = l98Var2.r;
                    cndVar.b(fqd.v0(null, z3 ? fqd.Z5 : fqd.Y5, false), z3);
                    l98Var2.n.j3.O(true);
                    e28 e28Var = l98Var2.f;
                    if (e28Var != null) {
                        e28Var.run();
                        break;
                    }
                } else if (i15 == -2) {
                    if (arrayList3.isEmpty() || l98Var2.h0()) {
                        if (l98Var2.h0()) {
                            arrayList3.clear();
                        }
                        int j = Utilities.j(480, i14 - 1, i13);
                        arrayList3.add(new i98(j, Utilities.j(1200, i14, j + 1)));
                    } else {
                        int i16 = ((i98) w50.g(1, arrayList3)).b;
                        int j2 = Utilities.j(i16 + 30, i14 - 1, i13);
                        arrayList3.add(new i98(j2, Utilities.j((i16 + 1560) / 2, i14, j2 + 1)));
                    }
                    e28 e28Var2 = l98Var2.f;
                    if (e28Var2 != null) {
                        e28Var2.run();
                    }
                    l98Var2.n.j3.O(true);
                    break;
                } else if (zaeVar3.a == 3 && (i = i15 / 3) >= 0 && i < arrayList3.size()) {
                    int i17 = i - 1;
                    i98 i98Var = i17 >= 0 ? (i98) arrayList3.get(i17) : null;
                    final i98 i98Var2 = (i98) arrayList3.get(i);
                    int i18 = i + 1;
                    i98 i98Var3 = i18 < arrayList3.size() ? (i98) arrayList3.get(i18) : null;
                    int i19 = zaeVar3.d % 3;
                    if (i19 == 0) {
                        Activity parentActivity = l98Var2.getParentActivity();
                        String M0 = oo6.M0(2131752693, null);
                        int i20 = i98Var2.a;
                        if (i98Var != null) {
                            i13 = i98Var.b + 1;
                        }
                        int i21 = i98Var2.b - 1;
                        final Object[] objArr2 = objArr == true ? 1 : 0;
                        dl.U(parentActivity, M0, i20, i13, i21, new ege() { // from class: k98
                            @Override // ege
                            public final void a(Object obj4) {
                                byte b4 = objArr2;
                                i98 i98Var4 = i98Var2;
                                View view3 = view2;
                                l98 l98Var3 = l98Var2;
                                Integer num = (Integer) obj4;
                                switch (b4) {
                                    case 0:
                                        boolean i0 = l98Var3.i0();
                                        int intValue = num.intValue();
                                        i98Var4.a = intValue;
                                        ((ymd) view3).w(i98.a(intValue), true);
                                        if (i0 != l98Var3.i0()) {
                                            l98Var3.n.j3.O(true);
                                        }
                                        e28 e28Var3 = l98Var3.f;
                                        if (e28Var3 != null) {
                                            e28Var3.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        boolean i02 = l98Var3.i0();
                                        int intValue2 = num.intValue();
                                        i98Var4.b = intValue2;
                                        ((ymd) view3).w(i98.a(intValue2), true);
                                        if (i02 != l98Var3.i0()) {
                                            l98Var3.n.j3.O(true);
                                        }
                                        e28 e28Var4 = l98Var3.f;
                                        if (e28Var4 != null) {
                                            e28Var4.run();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                    } else if (i19 == 1) {
                        Activity parentActivity2 = l98Var2.getParentActivity();
                        String M02 = oo6.M0(2131752699, null);
                        int i22 = i98Var2.b;
                        int i23 = i98Var2.a + 1;
                        if (i98Var3 != null) {
                            i14 = i98Var3.a - 1;
                        }
                        dl.U(parentActivity2, M02, i22, i23, i14, new ege() { // from class: k98
                            @Override // ege
                            public final void a(Object obj4) {
                                byte b4 = b2;
                                i98 i98Var4 = i98Var2;
                                View view3 = view2;
                                l98 l98Var3 = l98Var2;
                                Integer num = (Integer) obj4;
                                switch (b4) {
                                    case 0:
                                        boolean i0 = l98Var3.i0();
                                        int intValue = num.intValue();
                                        i98Var4.a = intValue;
                                        ((ymd) view3).w(i98.a(intValue), true);
                                        if (i0 != l98Var3.i0()) {
                                            l98Var3.n.j3.O(true);
                                        }
                                        e28 e28Var3 = l98Var3.f;
                                        if (e28Var3 != null) {
                                            e28Var3.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        boolean i02 = l98Var3.i0();
                                        int intValue2 = num.intValue();
                                        i98Var4.b = intValue2;
                                        ((ymd) view3).w(i98.a(intValue2), true);
                                        if (i02 != l98Var3.i0()) {
                                            l98Var3.n.j3.O(true);
                                        }
                                        e28 e28Var4 = l98Var3.f;
                                        if (e28Var4 != null) {
                                            e28Var4.run();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                    } else if (i19 == 2) {
                        arrayList3.remove(i);
                        if (arrayList3.isEmpty()) {
                            arrayList3.add(new i98(0, 1439));
                        }
                        l98Var2.n.j3.O(true);
                        e28 e28Var3 = l98Var2.f;
                        if (e28Var3 != null) {
                            e28Var3.run();
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // oca
    public final void k(int i) {
        z48 z48Var = (z48) this.b;
        if (z48Var.f == null && !z48Var.h.e()) {
            z48Var.n.c.c();
        }
        z48Var.f();
    }

    @Override // dc7
    public final Object m(ma7 ma7Var, l97 l97Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                ac7 ac7Var = (ac7) obj;
                if (ma7Var.i()) {
                    return g06.b;
                }
                ma7Var.t();
                ac7Var.f(ma7Var.t, l97Var);
                gc7.W(ma7Var, l97Var, i, new vra(0));
                return g06.b;
            default:
                return ma7Var.o(l97Var, r06.u((x57) obj), -1, -9223372036854775807L);
        }
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        int i2;
        e3a e3aVar;
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                hs6 hs6Var = (hs6) obj;
                Bundle bundle = new Bundle();
                bundle.putString("phone", hs6Var.M);
                bundle.putString("ephone", hs6Var.N);
                bundle.putString("phoneFormated", hs6Var.P);
                nvc nvcVar = new nvc();
                nvcVar.phone_number = hs6Var.P;
                nvcVar.phone_code_hash = hs6Var.Q;
                hs6Var.d0.getConnectionsManager().sendRequest(nvcVar, new xr6(hs6Var, bundle, nvcVar, b3), 10);
                break;
            case 1:
                ps6 ps6Var = (ps6) obj;
                ps6Var.H.f2(ps6Var.s, ps6Var.w, ps6Var.x);
                break;
            case 2:
                it6 it6Var = (it6) obj;
                vu6 vu6Var = it6Var.K;
                vu6Var.R1(0, true);
                lqc lqcVar = new lqc();
                lqcVar.reason = "Forgot password";
                i2 = ((e) vu6Var).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(lqcVar, new jk5(it6Var, (byte) 5), 10);
                break;
            case 24:
                ((b58) obj).run();
                break;
            default:
                h58 h58Var = ((e58) obj).b;
                SparseArray sparseArray = h58Var.M;
                ArrayList arrayList = new ArrayList();
                for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                    f58 f58Var = (f58) sparseArray.valueAt(i3);
                    TLRPC.Document document = f58Var.e;
                    if (document != null) {
                        arrayList.add(document);
                        d3a d3aVar = h58Var.getMediaDataController().D0;
                        TLRPC.Document document2 = f58Var.e;
                        ArrayList arrayList2 = d3aVar.e;
                        if (document2 != null) {
                            if (!d3aVar.f) {
                                d3aVar.f(true);
                                d3aVar.f = true;
                            }
                            int i4 = 0;
                            while (true) {
                                if (i4 < arrayList2.size()) {
                                    if (((c3a) arrayList2.get(i4)).a == null || ((c3a) arrayList2.get(i4)).a.id != document2.id) {
                                        i4++;
                                    } else {
                                        arrayList2.remove(i4);
                                    }
                                }
                            }
                        }
                    }
                    if (f58Var.g != null && (e3aVar = (e3a) h58Var.getMediaDataController().d0.get(f58Var.g)) != null) {
                        e3aVar.c = true;
                        e3aVar.a();
                        int i5 = e3aVar.a;
                        gk4 I = gk4.I(i5);
                        String str = e3aVar.b;
                        I.b(str, false);
                        c57.e0(i5).l1(str, null, true);
                    }
                    if (f58Var == h58Var.K) {
                        h58Var.Q = null;
                        h58Var.K = (f58) h58Var.b.get(0);
                        h58Var.L = true;
                    }
                    h58Var.a.remove(f58Var);
                    h58Var.c.remove(f58Var);
                }
                h58Var.getMediaDataController().D0.h();
                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                    TLRPC.Document document3 = (TLRPC.Document) arrayList.get(i6);
                    psc pscVar = new psc();
                    TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                    pscVar.id = tL_inputDocument;
                    tL_inputDocument.id = document3.id;
                    tL_inputDocument.access_hash = document3.access_hash;
                    byte[] bArr = document3.file_reference;
                    tL_inputDocument.file_reference = bArr;
                    if (bArr == null) {
                        tL_inputDocument.file_reference = new byte[0];
                    }
                    pscVar.unsave = true;
                    h58Var.getConnectionsManager().sendRequest(pscVar, new bj2(b2));
                }
                h58Var.l0();
                h58Var.q0();
                h58Var.e.f();
                dfVar.dismiss();
                break;
        }
    }

    @Override // rz5
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        MusicPlayerService musicPlayerService = (MusicPlayerService) this.b;
        boolean z4 = MusicPlayerService.s;
        if (!z || TextUtils.isEmpty(musicPlayerService.n)) {
            return;
        }
        hh7 hh7Var = MediaController.x().y0;
        if (hh7Var != null) {
            musicPlayerService.a(hh7Var, true);
        }
        musicPlayerService.n = null;
    }

    public /* synthetic */ as6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // oca
    public final void L(ArrayList arrayList) {
    }

    @Override // rz5
    public final void v(ImageReceiver imageReceiver) {
    }

    private final void g(float f, int i) {
    }

    private final void l(float f, int i) {
    }

    @Override // rz5
    public final void N(int i, Drawable drawable) {
    }
}
