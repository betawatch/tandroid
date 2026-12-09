// default package

import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.media3.decoder.SimpleDecoderOutputBuffer;
import androidx.media3.decoder.ffmpeg.FfmpegAudioDecoder;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.OnTokenCanceledListener;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.WriteToSocketDelegate;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ExternalActionActivity;
import org.telegram.ui.FiltersSetupActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nw3 implements bya, vd, ke9, o7, elc, ud6, z68, cc3, WriteToSocketDelegate, m8, se9, OnTokenCanceledListener, vj0, wi9, xe9, OnSuccessListener, gz7, v35 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ nw3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // cc3
    public final void a(dc3 dc3Var) {
        ((FfmpegAudioDecoder) this.b).o((SimpleDecoderOutputBuffer) dc3Var);
    }

    @Override // z68
    public final void b(b78 b78Var) {
        ExternalActionActivity externalActionActivity = (ExternalActionActivity) this.b;
        ArrayList arrayList = ExternalActionActivity.y;
        bna.B = false;
        Intent intent = externalActionActivity.h;
        if (intent != null) {
            externalActionActivity.d(intent, externalActionActivity.n, externalActionActivity.w, true, externalActionActivity.r, externalActionActivity.s ? 1 : 0);
            externalActionActivity.h = null;
        }
        externalActionActivity.c.e0();
        if (bm.R1()) {
            externalActionActivity.d.e0();
        }
        dv7.e().k(dv7.q0, b78Var);
    }

    @Override // vj0
    public final long c(long j) {
        return wkc.j((j * r8.e) / 1000000, 0L, ((on4) this.b).j - 1);
    }

    @Override // xe9
    public final boolean d(int i, View view) {
        mx4 mx4Var = (mx4) this.b;
        ArrayList arrayList = mx4Var.c0;
        ArrayList arrayList2 = mx4Var.k0;
        if (i < 2 || mx4Var.a0 == null || !(view instanceof ix4)) {
            return false;
        }
        int i2 = i - 2;
        if (mx4Var.d0) {
            if (i2 == 0) {
                return false;
            }
            i2 = i - 3;
        } else if (mx4Var.e0) {
            if (i2 >= 0 && i2 < arrayList.size()) {
                return false;
            }
            i2 -= arrayList.size();
        }
        if (i2 < 0 || i2 >= mx4Var.g0.size()) {
            return false;
        }
        hu6 hu6Var = (hu6) mx4Var.g0.get(i2);
        if (!arrayList2.isEmpty() || mx4Var.R) {
            return false;
        }
        if (arrayList2.contains(hu6Var)) {
            arrayList2.remove(hu6Var);
        } else {
            if (arrayList2.size() + 1 > mx4Var.S) {
                int i3 = -mx4Var.O;
                mx4Var.O = i3;
                bm.D3(i3, view, null);
                gy0.E.a();
                return true;
            }
            arrayList2.add(hu6Var);
        }
        bm.Y3(mx4Var.d);
        mx4Var.k();
        return true;
    }

    @Override // ke9
    public final void e() {
        ((ry3) this.b).invalidate();
    }

    @Override // gz7
    public final sbd f0(View view, sbd sbdVar) {
        ((j15) this.b).m1.j(sbdVar);
        return sbd.b;
    }

    @Override // v35
    public final int g() {
        return nwb.w0(nwb.a7, ((d25) this.b).H0);
    }

    @Override // m8
    public final void h(KeyEvent keyEvent) {
        th4 th4Var = (th4) this.b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && th4Var.y.isShowing()) {
            th4Var.y.d(true);
        }
    }

    @Override // elc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        TLRPC.StickerSet stickerSet;
        float f;
        TLRPC.StickerSet stickerSet2;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 5:
                a44 a44Var = (a44) obj3;
                sgc sgcVar = (sgc) obj;
                View view = (View) obj2;
                v34 v34Var = a44Var.c;
                a54 a54Var = a44Var.G;
                nn0 nn0Var = a54Var.b;
                Object obj4 = sgcVar.H;
                if (obj4 instanceof TLRPC.StickerSetCovered) {
                    t34 t34Var = (t34) sgcVar.I;
                    long j = a44Var.d;
                    TLRPC.StickerSet stickerSet3 = ((TLRPC.StickerSetCovered) obj4).set;
                    long j2 = stickerSet3.id;
                    if (j == j2) {
                        a44Var.d = 0L;
                        stickerSet3 = null;
                    } else {
                        a44Var.d = j2;
                        a44Var.f = t34Var.d;
                        a44Var.e = stickerSet3;
                    }
                    stickerSet = stickerSet3;
                } else {
                    if (obj4 instanceof TLRPC.TL_messages_stickerSet) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj4;
                        long j3 = a44Var.d;
                        TLRPC.StickerSet stickerSet4 = tL_messages_stickerSet.set;
                        long j4 = stickerSet4.id;
                        if (j3 == j4) {
                            a44Var.d = 0L;
                        } else {
                            a44Var.d = j4;
                            a44Var.f = tL_messages_stickerSet.documents;
                            a44Var.e = stickerSet4;
                            stickerSet = stickerSet4;
                        }
                    }
                    stickerSet = null;
                }
                int childCount = v34Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    ks4 ks4Var = (ks4) v34Var.getChildAt(i);
                    if (ks4Var != view) {
                        ks4Var.a(false, true);
                    }
                }
                if (a44Var.d != 0 && a44Var.f.size() < a44Var.e.count) {
                    dy6 d0 = dy6.d0(a54Var.d1);
                    TLRPC.StickerSet stickerSet5 = a44Var.e;
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                    tL_inputStickerSetID.id = stickerSet5.id;
                    tL_inputStickerSetID.access_hash = stickerSet5.access_hash;
                    TLRPC.TL_messages_stickerSet n0 = d0.n0(tL_inputStickerSetID, false);
                    if (n0 != null) {
                        a44Var.f = n0.documents;
                    }
                }
                TLObject tLObject = (TLObject) sgcVar.H;
                js4 js4Var = a54Var.M;
                ArrayList arrayList = a44Var.f;
                a54Var.J(js4Var, tLObject, stickerSet, (arrayList == null || arrayList.isEmpty()) ? null : (TLRPC.Document) a44Var.f.get(0), true, nn0Var.e > 0.0f);
                ((ks4) view).a(a44Var.d != 0, true);
                nn0Var.a(a44Var.d != 0, true);
                a44Var.f();
                a54Var.W.a();
                if (a44Var.d != 0) {
                    v34Var.S1(view);
                    break;
                }
                break;
            case 6:
            default:
                t54 t54Var = (t54) obj3;
                View view2 = (View) obj2;
                if (((sgc) obj).d == 1 && t54Var.b != null) {
                    boolean z = !t54Var.c;
                    t54Var.c = z;
                    yp0 yp0Var = t54Var.h;
                    if (yp0Var != null) {
                        yp0Var.a(Boolean.valueOf(z), Boolean.valueOf(t54Var.d), Boolean.valueOf(t54Var.e));
                    }
                    ((ktb) view2).setChecked(t54Var.c);
                    t54Var.f.h3.O(true);
                    break;
                }
                break;
            case 7:
                v44 v44Var = (v44) obj3;
                sgc sgcVar2 = (sgc) obj;
                View view3 = (View) obj2;
                v34 v34Var2 = v44Var.c;
                a54 a54Var2 = v44Var.R;
                nn0 nn0Var2 = a54Var2.a;
                Object obj5 = sgcVar2.H;
                if (obj5 instanceof TLRPC.StickerSetCovered) {
                    t34 t34Var2 = (t34) sgcVar2.I;
                    long j5 = v44Var.d;
                    TLRPC.StickerSet stickerSet6 = ((TLRPC.StickerSetCovered) obj5).set;
                    f = 0.0f;
                    long j6 = stickerSet6.id;
                    if (j5 == j6) {
                        v44Var.d = 0L;
                        stickerSet6 = null;
                    } else {
                        v44Var.d = j6;
                        v44Var.f = t34Var2.d;
                        v44Var.e = stickerSet6;
                    }
                    stickerSet2 = stickerSet6;
                } else {
                    f = 0.0f;
                    if (obj5 instanceof TLRPC.TL_messages_stickerSet) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj5;
                        long j7 = v44Var.d;
                        stickerSet2 = tL_messages_stickerSet2.set;
                        long j8 = stickerSet2.id;
                        if (j7 == j8) {
                            v44Var.d = 0L;
                        } else {
                            v44Var.d = j8;
                            v44Var.f = tL_messages_stickerSet2.documents;
                            v44Var.e = stickerSet2;
                        }
                    }
                    stickerSet2 = null;
                }
                int childCount2 = v34Var2.getChildCount();
                for (int i2 = 0; i2 < childCount2; i2++) {
                    ks4 ks4Var2 = (ks4) v34Var2.getChildAt(i2);
                    if (ks4Var2 != view3) {
                        ks4Var2.a(false, true);
                    }
                }
                if (v44Var.d != 0 && v44Var.f.size() < v44Var.e.count) {
                    dy6 d02 = dy6.d0(a54Var2.d1);
                    TLRPC.StickerSet stickerSet7 = v44Var.e;
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID2 = new TLRPC.TL_inputStickerSetID();
                    tL_inputStickerSetID2.id = stickerSet7.id;
                    tL_inputStickerSetID2.access_hash = stickerSet7.access_hash;
                    TLRPC.TL_messages_stickerSet n02 = d02.n0(tL_inputStickerSetID2, false);
                    if (n02 != null) {
                        v44Var.f = n02.documents;
                    }
                }
                TLObject tLObject2 = (TLObject) sgcVar2.H;
                js4 js4Var2 = a54Var2.O;
                ArrayList arrayList2 = v44Var.f;
                a54Var2.J(js4Var2, tLObject2, stickerSet2, (arrayList2 == null || arrayList2.isEmpty()) ? null : (TLRPC.Document) v44Var.f.get(0), false, nn0Var2.e > f);
                ((ks4) view3).a(v44Var.d != 0, true);
                nn0Var2.a(v44Var.d != 0, true);
                v44Var.f();
                a54Var2.H0.a();
                if (v44Var.d != 0) {
                    v34Var2.S1(view3);
                    break;
                }
                break;
        }
    }

    @Override // ud6
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 9:
                ((co8) obj).B((gz6) obj2);
                break;
            case 10:
                ((co8) obj).l((y00) obj2);
                break;
            case 11:
                ((co8) obj).m((oac) obj2);
                break;
            case 12:
                ((co8) obj).x((w63) obj2);
                break;
            case 13:
                ((co8) obj).B(((w84) obj2).a.Q);
                break;
            case 14:
                ((co8) obj).L((xl7) obj2);
                break;
            default:
                ((co8) obj).G((mh9) obj2);
                break;
        }
    }

    @Override // bya
    public final void j(wxa wxaVar, float f, float f2) {
        ((ow3) this.b).i(wxaVar, f, f2);
    }

    @Override // o7
    public final void k(int i) {
        ArrayList arrayList;
        String str;
        y04 y04Var = (y04) this.b;
        Pattern pattern = y04.L1;
        e eVar = y04Var.i1;
        k04 k04Var = y04Var.k1;
        if (k04Var == null || (arrayList = k04Var.b) == null || arrayList.isEmpty()) {
            return;
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) k04Var.b.get(0);
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        if (stickerSet == null || !stickerSet.emojis) {
            str = "https://" + xi7.s1(y04Var.a).P2 + "/addstickers/" + tL_messages_stickerSet.set.short_name;
        } else {
            str = "https://" + xi7.s1(y04Var.a).P2 + "/addemoji/" + tL_messages_stickerSet.set.short_name;
        }
        String str2 = str;
        if (i != 1) {
            if (i == 2) {
                try {
                    bm.g(str2);
                    new m41((FrameLayout) y04Var.b, y04Var.H0).k(false).j();
                    return;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            }
            return;
        }
        Context parentActivity = eVar != null ? eVar.getParentActivity() : null;
        if (parentActivity == null) {
            parentActivity = y04Var.getContext();
        }
        n04 n04Var = new n04(y04Var, parentActivity, str2, str2, y04Var.H0);
        if (eVar != null) {
            eVar.showDialog(n04Var);
        } else {
            n04Var.show();
        }
    }

    @Override // vd
    public final void m(de deVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                ((uw3) obj).a.d.p();
                break;
            case 6:
                dy6 d0 = dy6.d0(((s44) obj).w.d1);
                d0.getConnectionsManager().sendRequest(new TLRPC.TL_messages_clearRecentStickers(), new zu6(d0, (byte) 2));
                break;
            default:
                ((cl7) obj).run();
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnTokenCanceledListener
    public final void onCanceled() {
        Runnable runnable = ((Runnable[]) this.b)[0];
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ((u33) this.b).invoke(obj);
    }

    @Override // wi9
    public final void q(long j, z58 z58Var) {
        t4e.a(j, z58Var, ((ru4) this.b).K);
    }

    @Override // org.telegram.tgnet.WriteToSocketDelegate
    public final void run() {
        Utilities.d.b(new ug4((yg4) this.b, (byte) 3));
    }

    @Override // se9
    public final int run() {
        return ((FiltersSetupActivity) this.b).x;
    }
}
