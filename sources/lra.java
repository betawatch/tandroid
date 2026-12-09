// default package

import android.app.Activity;
import android.content.SharedPreferences;
import android.text.SpannableStringBuilder;
import android.util.LongSparseArray;
import android.view.View;
import android.widget.TableRow;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.f0;
import org.telegram.ui.Components.h0;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lra implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lra(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        e Q;
        TLRPC.Chat chat;
        int i;
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                pra praVar = (pra) obj;
                if (praVar.d != null) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    nra nraVar = praVar.d;
                    int i2 = praVar.c[intValue];
                    pa7 pa7Var = praVar.b[intValue];
                    kk4 kk4Var = ((ik4) ((oo6) nraVar).a).d;
                    SpannableStringBuilder[] spannableStringBuilderArr = kk4.t0;
                    kk4Var.e(i2, praVar, pa7Var, intValue);
                    break;
                }
                break;
            case 1:
                aua auaVar = (aua) obj;
                if (!auaVar.y.f && auaVar.E.f) {
                    if (auaVar.x.f) {
                        xta xtaVar = auaVar.a;
                        int i3 = auaVar.b;
                        d6 d6Var = xtaVar.k0;
                        if (d6Var != null) {
                            d6Var.b(i3);
                            break;
                        }
                    } else if (auaVar.c == zta.b) {
                        bm.D3(4.0f, auaVar, null);
                        break;
                    }
                }
                break;
            case 2:
                ((qza) obj).dismiss();
                break;
            case 3:
                ((TableRow) obj).performClick();
                break;
            case 4:
                ((a1b) obj).run();
                break;
            case 5:
                ((a1b) obj).run();
                break;
            case 6:
                m2b m2bVar = (m2b) obj;
                new o7b(m2bVar.b, m2bVar.g).show();
                break;
            case 7:
                ((f3b) obj).dismiss();
                break;
            case 8:
                ((z5b) obj).run();
                break;
            case 9:
                if (((l7b) ((ls0) obj).d).e > 0 && (Q = LaunchActivity.Q()) != null) {
                    jh0 jh0Var = new jh0();
                    jh0Var.a = true;
                    Q.showAsSheet(new y7b(), jh0Var);
                    break;
                }
                break;
            case 10:
                ((qab) obj).dismiss();
                e Q2 = LaunchActivity.Q();
                if (Q2 != null) {
                    Q2.showDialog(new ys8(Q2, 14, false));
                    break;
                }
                break;
            case 11:
                ((kbb) obj).b.getImageReceiver().w0(false);
                break;
            case 12:
                bm.g3((ku9) obj, 100L);
                break;
            case 13:
                bcb bcbVar = (bcb) obj;
                TextView textView = bcbVar.F;
                TextView textView2 = bcbVar.E;
                ps8 ps8Var = bcbVar.G;
                if (ps8Var.getVisibility() != 0 || !ps8Var.w.isEnabled()) {
                    if (textView2.getVisibility() == 0 && textView2.isEnabled()) {
                        textView2.performClick();
                        break;
                    } else if (textView.getVisibility() == 0 && textView.isEnabled()) {
                        textView.performClick();
                        break;
                    }
                } else {
                    ps8Var.performClick();
                    break;
                }
                break;
            case 14:
                mdb mdbVar = (mdb) obj;
                LongSparseArray longSparseArray = mdbVar.n;
                pb4 pb4Var = (pb4) view.getParent();
                TLRPC.StickerSetCovered stickerSet = pb4Var.getStickerSet();
                if (stickerSet != null && mdbVar.h.indexOfKey(stickerSet.set.id) < 0 && longSparseArray.indexOfKey(stickerSet.set.id) < 0) {
                    if (pb4Var.r) {
                        longSparseArray.put(stickerSet.set.id, stickerSet);
                        mdbVar.e.a.h(pb4Var.getStickerSet());
                        break;
                    } else {
                        mdbVar.F(stickerSet, pb4Var);
                        break;
                    }
                }
                break;
            case 15:
                ((xgb) obj).onBackPressed();
                break;
            case 16:
                hhb hhbVar = (hhb) obj;
                hhbVar.onClick(hhbVar.b);
                break;
            case 17:
                vhb vhbVar = (vhb) ((w68) obj).h;
                if (vhbVar != null) {
                    vhbVar.run();
                    break;
                }
                break;
            case 18:
                ikb ikbVar = (ikb) obj;
                ikbVar.b.u1.animate().alpha(0.0f).setDuration(150L).setListener(new skb(ikbVar, b2)).start();
                break;
            case 19:
                ((fqb) obj).dismiss();
                break;
            case 20:
                exb exbVar = (exb) obj;
                bna.C0 = !bna.C0;
                SharedPreferences.Editor edit = xi7.e1().edit();
                edit.putBoolean("compactMode", bna.C0);
                edit.apply();
                nwb.j(false, false);
                exbVar.c.setChecked(bna.C0);
                gzb gzbVar = exbVar.a;
                for (vd2 vd2Var : gzbVar.getCells()) {
                    vd2Var.getMessageObject().S1 = false;
                    vd2Var.I1();
                    vd2Var.requestLayout();
                }
                gzbVar.invalidate();
                dv7.e().k(dv7.E4, new Object[0]);
                break;
            case 21:
                f0 f0Var = ((h0) obj).b;
                f0Var.setText("");
                bm.H3(f0Var);
                break;
            case 22:
                ((z1c) obj).b(true);
                break;
            case 23:
                ((z1c) ((jo0) obj).c).b(true);
                break;
            case 24:
                p5c p5cVar = (p5c) obj;
                ArrayList arrayList = p5cVar.f;
                HashSet hashSet = p5cVar.x;
                if (!hashSet.isEmpty()) {
                    TLRPC.User X1 = p5cVar.getMessagesController().X1(Long.valueOf(p5cVar.getUserConfig().e()));
                    ArrayList arrayList2 = new ArrayList();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        if (hashSet.contains(Long.valueOf(((TLRPC.Chat) arrayList.get(i4)).id))) {
                            arrayList2.add((TLRPC.Chat) arrayList.get(i4));
                        }
                    }
                    for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                        TLRPC.Chat chat2 = (TLRPC.Chat) arrayList2.get(i5);
                        p5cVar.getMessagesController().b4(chat2, false);
                        p5cVar.getMessagesController().d0(chat2.id, X1);
                    }
                    p5cVar.finishFragment();
                    break;
                }
                break;
            case 25:
                ((e6c) obj).b.getImageReceiver().w0(false);
                break;
            case 26:
                ((dcc) obj).dismiss();
                break;
            case 27:
                kw1 kw1Var = ((lt1) obj).E;
                if (kw1Var.getUserConfig().p() || ((chat = kw1Var.e) != null && chat.autotranslation)) {
                    kw1Var.getMessagesController().l4.L(kw1Var.a(), !r8.B(r0));
                } else {
                    i = ((e) kw1Var).currentAccount;
                    xi7.s1(i).Z3.edit().putInt("dialog_show_translate_count" + kw1Var.a(), 14).commit();
                    kw1Var.showDialog(new ys8((e) kw1Var, 13, false));
                }
                kw1Var.Bd(true);
                break;
            case 28:
                v11.w((Activity) obj, "https://fragment.com/", false);
                break;
            default:
                ((myc) obj).dismiss();
                break;
        }
    }
}
