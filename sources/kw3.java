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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kw3 implements nd, xc9, n7, dkc, kc6, l58, sb3, WriteToSocketDelegate, l8, ed9, OnTokenCanceledListener, lj0, ih9, jd9, OnSuccessListener, ux7, k25 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kw3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ux7
    public final tad A0(View view, tad tadVar) {
        ((zz4) this.b).m1.j(tadVar);
        return tad.b;
    }

    @Override // sb3
    public final void a(tb3 tb3Var) {
        ((FfmpegAudioDecoder) this.b).o((SimpleDecoderOutputBuffer) tb3Var);
    }

    @Override // jd9
    public final boolean c(int i, View view) {
        cx4 cx4Var = (cx4) this.b;
        ArrayList arrayList = cx4Var.c0;
        ArrayList arrayList2 = cx4Var.k0;
        if (i < 2 || cx4Var.a0 == null || !(view instanceof yw4)) {
            return false;
        }
        int i2 = i - 2;
        if (cx4Var.d0) {
            if (i2 == 0) {
                return false;
            }
            i2 = i - 3;
        } else if (cx4Var.e0) {
            if (i2 >= 0 && i2 < arrayList.size()) {
                return false;
            }
            i2 -= arrayList.size();
        }
        if (i2 < 0 || i2 >= cx4Var.g0.size()) {
            return false;
        }
        ws6 ws6Var = (ws6) cx4Var.g0.get(i2);
        if (!arrayList2.isEmpty() || cx4Var.R) {
            return false;
        }
        if (arrayList2.contains(ws6Var)) {
            arrayList2.remove(ws6Var);
        } else {
            if (arrayList2.size() + 1 > cx4Var.S) {
                int i3 = -cx4Var.O;
                cx4Var.O = i3;
                pl.C3(i3, view, null);
                wx0.E.a();
                return true;
            }
            arrayList2.add(ws6Var);
        }
        pl.X3(cx4Var.d);
        cx4Var.k();
        return true;
    }

    @Override // lj0
    public final long d(long j) {
        return wjc.j((j * r8.e) / 1000000, 0L, ((in4) this.b).j - 1);
    }

    @Override // xc9
    public final void e() {
        ((jy3) this.b).invalidate();
    }

    @Override // k25
    public final int g() {
        return lvb.v0(lvb.a7, ((t05) this.b).H0);
    }

    @Override // n7
    public final void h(int i) {
        ArrayList arrayList;
        String str;
        p04 p04Var = (p04) this.b;
        Pattern pattern = p04.L1;
        e eVar = p04Var.i1;
        b04 b04Var = p04Var.k1;
        if (b04Var == null || (arrayList = b04Var.b) == null || arrayList.isEmpty()) {
            return;
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) b04Var.b.get(0);
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        if (stickerSet == null || !stickerSet.emojis) {
            str = "https://" + kh7.s1(p04Var.a).P2 + "/addstickers/" + tL_messages_stickerSet.set.short_name;
        } else {
            str = "https://" + kh7.s1(p04Var.a).P2 + "/addemoji/" + tL_messages_stickerSet.set.short_name;
        }
        String str2 = str;
        if (i != 1) {
            if (i == 2) {
                try {
                    pl.g(str2);
                    new c41((FrameLayout) p04Var.b, p04Var.H0).k(false).j();
                    return;
                } catch (Exception e) {
                    ef4.g(e, true);
                    return;
                }
            }
            return;
        }
        Context parentActivity = eVar != null ? eVar.getParentActivity() : null;
        if (parentActivity == null) {
            parentActivity = p04Var.getContext();
        }
        e04 e04Var = new e04(p04Var, parentActivity, str2, str2, p04Var.H0);
        if (eVar != null) {
            eVar.showDialog(e04Var);
        } else {
            e04Var.show();
        }
    }

    @Override // l58
    public final void i(n58 n58Var) {
        ExternalActionActivity externalActionActivity = (ExternalActionActivity) this.b;
        ArrayList arrayList = ExternalActionActivity.y;
        tla.A = false;
        Intent intent = externalActionActivity.h;
        if (intent != null) {
            externalActionActivity.d(intent, externalActionActivity.n, externalActionActivity.w, true, externalActionActivity.r, externalActionActivity.s ? 1 : 0);
            externalActionActivity.h = null;
        }
        externalActionActivity.c.e0();
        if (pl.Q1()) {
            externalActionActivity.d.e0();
        }
        rt7.e().k(rt7.q0, n58Var);
    }

    @Override // kc6
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 8:
                ((om8) obj).B((vx6) obj2);
                break;
            case 9:
                ((om8) obj).l((o00) obj2);
                break;
            case 10:
                ((om8) obj).m((o9c) obj2);
                break;
            case 11:
                ((om8) obj).x((m63) obj2);
                break;
            case 12:
                ((om8) obj).B(((o84) obj2).a.Q);
                break;
            case 13:
                ((om8) obj).L((lk7) obj2);
                break;
            default:
                ((om8) obj).G((yf9) obj2);
                break;
        }
    }

    @Override // dkc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        TLRPC.StickerSet stickerSet;
        float f;
        TLRPC.StickerSet stickerSet2;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 4:
                s34 s34Var = (s34) obj3;
                rfc rfcVar = (rfc) obj;
                View view = (View) obj2;
                n34 n34Var = s34Var.c;
                s44 s44Var = s34Var.G;
                dn0 dn0Var = s44Var.b;
                Object obj4 = rfcVar.H;
                if (obj4 instanceof TLRPC.StickerSetCovered) {
                    l34 l34Var = (l34) rfcVar.I;
                    long j = s34Var.d;
                    TLRPC.StickerSet stickerSet3 = ((TLRPC.StickerSetCovered) obj4).set;
                    long j2 = stickerSet3.id;
                    if (j == j2) {
                        s34Var.d = 0L;
                        stickerSet3 = null;
                    } else {
                        s34Var.d = j2;
                        s34Var.f = l34Var.d;
                        s34Var.e = stickerSet3;
                    }
                    stickerSet = stickerSet3;
                } else {
                    if (obj4 instanceof TLRPC.TL_messages_stickerSet) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj4;
                        long j3 = s34Var.d;
                        TLRPC.StickerSet stickerSet4 = tL_messages_stickerSet.set;
                        long j4 = stickerSet4.id;
                        if (j3 == j4) {
                            s34Var.d = 0L;
                        } else {
                            s34Var.d = j4;
                            s34Var.f = tL_messages_stickerSet.documents;
                            s34Var.e = stickerSet4;
                            stickerSet = stickerSet4;
                        }
                    }
                    stickerSet = null;
                }
                int childCount = n34Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    cs4 cs4Var = (cs4) n34Var.getChildAt(i);
                    if (cs4Var != view) {
                        cs4Var.a(false, true);
                    }
                }
                if (s34Var.d != 0 && s34Var.f.size() < s34Var.e.count) {
                    sw6 d0 = sw6.d0(s44Var.d1);
                    TLRPC.StickerSet stickerSet5 = s34Var.e;
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                    tL_inputStickerSetID.id = stickerSet5.id;
                    tL_inputStickerSetID.access_hash = stickerSet5.access_hash;
                    TLRPC.TL_messages_stickerSet n0 = d0.n0(tL_inputStickerSetID, false);
                    if (n0 != null) {
                        s34Var.f = n0.documents;
                    }
                }
                TLObject tLObject = (TLObject) rfcVar.H;
                bs4 bs4Var = s44Var.M;
                ArrayList arrayList = s34Var.f;
                s44Var.I(bs4Var, tLObject, stickerSet, (arrayList == null || arrayList.isEmpty()) ? null : (TLRPC.Document) s34Var.f.get(0), true, dn0Var.e > 0.0f);
                ((cs4) view).a(s34Var.d != 0, true);
                dn0Var.a(s34Var.d != 0, true);
                s34Var.f();
                s44Var.W.a();
                if (s34Var.d != 0) {
                    n34Var.R1(view);
                    break;
                }
                break;
            case 5:
            default:
                l54 l54Var = (l54) obj3;
                View view2 = (View) obj2;
                if (((rfc) obj).d == 1 && l54Var.b != null) {
                    boolean z = !l54Var.c;
                    l54Var.c = z;
                    op0 op0Var = l54Var.h;
                    if (op0Var != null) {
                        op0Var.a(Boolean.valueOf(z), Boolean.valueOf(l54Var.d), Boolean.valueOf(l54Var.e));
                    }
                    ((hsb) view2).setChecked(l54Var.c);
                    l54Var.f.g3.O(true);
                    break;
                }
                break;
            case 6:
                n44 n44Var = (n44) obj3;
                rfc rfcVar2 = (rfc) obj;
                View view3 = (View) obj2;
                n34 n34Var2 = n44Var.c;
                s44 s44Var2 = n44Var.R;
                dn0 dn0Var2 = s44Var2.a;
                Object obj5 = rfcVar2.H;
                if (obj5 instanceof TLRPC.StickerSetCovered) {
                    l34 l34Var2 = (l34) rfcVar2.I;
                    long j5 = n44Var.d;
                    TLRPC.StickerSet stickerSet6 = ((TLRPC.StickerSetCovered) obj5).set;
                    f = 0.0f;
                    long j6 = stickerSet6.id;
                    if (j5 == j6) {
                        n44Var.d = 0L;
                        stickerSet6 = null;
                    } else {
                        n44Var.d = j6;
                        n44Var.f = l34Var2.d;
                        n44Var.e = stickerSet6;
                    }
                    stickerSet2 = stickerSet6;
                } else {
                    f = 0.0f;
                    if (obj5 instanceof TLRPC.TL_messages_stickerSet) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj5;
                        long j7 = n44Var.d;
                        stickerSet2 = tL_messages_stickerSet2.set;
                        long j8 = stickerSet2.id;
                        if (j7 == j8) {
                            n44Var.d = 0L;
                        } else {
                            n44Var.d = j8;
                            n44Var.f = tL_messages_stickerSet2.documents;
                            n44Var.e = stickerSet2;
                        }
                    }
                    stickerSet2 = null;
                }
                int childCount2 = n34Var2.getChildCount();
                for (int i2 = 0; i2 < childCount2; i2++) {
                    cs4 cs4Var2 = (cs4) n34Var2.getChildAt(i2);
                    if (cs4Var2 != view3) {
                        cs4Var2.a(false, true);
                    }
                }
                if (n44Var.d != 0 && n44Var.f.size() < n44Var.e.count) {
                    sw6 d02 = sw6.d0(s44Var2.d1);
                    TLRPC.StickerSet stickerSet7 = n44Var.e;
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID2 = new TLRPC.TL_inputStickerSetID();
                    tL_inputStickerSetID2.id = stickerSet7.id;
                    tL_inputStickerSetID2.access_hash = stickerSet7.access_hash;
                    TLRPC.TL_messages_stickerSet n02 = d02.n0(tL_inputStickerSetID2, false);
                    if (n02 != null) {
                        n44Var.f = n02.documents;
                    }
                }
                TLObject tLObject2 = (TLObject) rfcVar2.H;
                bs4 bs4Var2 = s44Var2.O;
                ArrayList arrayList2 = n44Var.f;
                s44Var2.I(bs4Var2, tLObject2, stickerSet2, (arrayList2 == null || arrayList2.isEmpty()) ? null : (TLRPC.Document) n44Var.f.get(0), false, dn0Var2.e > f);
                ((cs4) view3).a(n44Var.d != 0, true);
                dn0Var2.a(n44Var.d != 0, true);
                n44Var.f();
                s44Var2.H0.a();
                if (n44Var.d != 0) {
                    n34Var2.R1(view3);
                    break;
                }
                break;
        }
    }

    @Override // l8
    public final void m(KeyEvent keyEvent) {
        lh4 lh4Var = (lh4) this.b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && lh4Var.y.isShowing()) {
            lh4Var.y.d(true);
        }
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((mw3) obj).a.d.p();
                break;
            case 5:
                sw6 d0 = sw6.d0(((k44) obj).w.d1);
                d0.getConnectionsManager().sendRequest(new TLRPC.TL_messages_clearRecentStickers(), new ot6(d0, (byte) 2));
                break;
            case 23:
                ((qj7) obj).run();
                break;
            default:
                ((t15) obj).z0();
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
        ((j33) this.b).invoke(obj);
    }

    @Override // ih9
    public final void q(long j, l48 l48Var) {
        v3e.a(j, l48Var, ((iu4) this.b).K);
    }

    @Override // org.telegram.tgnet.WriteToSocketDelegate
    public final void run() {
        Utilities.d.b(new mg4((qg4) this.b, (byte) 3));
    }

    @Override // ed9
    public final int run() {
        return ((FiltersSetupActivity) this.b).x;
    }
}
