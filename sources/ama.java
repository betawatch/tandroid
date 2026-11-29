// default package

import android.app.Activity;
import android.content.SharedPreferences;
import android.text.SpannableStringBuilder;
import android.util.LongSparseArray;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.f0;
import org.telegram.ui.Components.h0;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ama implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ama(Object obj, byte b) {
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
                ema emaVar = (ema) obj;
                if (emaVar.d != null) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    cma cmaVar = emaVar.d;
                    int i2 = emaVar.c[intValue];
                    s67 s67Var = emaVar.b[intValue];
                    fi4 fi4Var = ((di4) ((ci4) cmaVar).b).d;
                    SpannableStringBuilder[] spannableStringBuilderArr = fi4.t0;
                    fi4Var.e(i2, emaVar, s67Var, intValue);
                    break;
                }
                break;
            case 1:
                hoa hoaVar = (hoa) obj;
                if (!hoaVar.y.f) {
                    if (hoaVar.x.f) {
                        eoa eoaVar = hoaVar.a;
                        boolean z = hoaVar.b;
                        d6 d6Var = eoaVar.f0;
                        if (d6Var != null) {
                            d6Var.b(z ? 1 : 0);
                            break;
                        }
                    } else if (hoaVar.c == goa.b) {
                        hm.A3(4.0f, hoaVar, null);
                        break;
                    }
                }
                break;
            case 2:
                ((bua) obj).dismiss();
                break;
            case 3:
                ((iva) obj).run();
                break;
            case 4:
                ((iva) obj).run();
                break;
            case 5:
                xwa xwaVar = (xwa) obj;
                new y1b(xwaVar.b, xwaVar.g).show();
                break;
            case 6:
                ((qxa) obj).dismiss();
                break;
            case 7:
                ((l0b) obj).run();
                break;
            case 8:
                if (((w1b) ((ds0) obj).d).e > 0 && (Q = LaunchActivity.Q()) != null) {
                    ch0 ch0Var = new ch0();
                    ch0Var.a = true;
                    Q.showAsSheet(new h2b(), ch0Var);
                    break;
                }
                break;
            case 9:
                ((a5b) obj).dismiss();
                e Q2 = LaunchActivity.Q();
                if (Q2 != null) {
                    Q2.showDialog(new jn8(Q2, 14, false));
                    break;
                }
                break;
            case 10:
                ((v5b) obj).b.getImageReceiver().w0(false);
                break;
            case 11:
                hm.d3((xy9) obj, 100L);
                break;
            case 12:
                m6b m6bVar = (m6b) obj;
                TextView textView = m6bVar.F;
                TextView textView2 = m6bVar.E;
                an8 an8Var = m6bVar.G;
                if (an8Var.getVisibility() != 0 || !an8Var.w.isEnabled()) {
                    if (textView2.getVisibility() == 0 && textView2.isEnabled()) {
                        textView2.performClick();
                        break;
                    } else if (textView.getVisibility() == 0 && textView.isEnabled()) {
                        textView.performClick();
                        break;
                    }
                } else {
                    an8Var.performClick();
                    break;
                }
                break;
            case 13:
                w7b w7bVar = (w7b) obj;
                LongSparseArray longSparseArray = w7bVar.n;
                ka4 ka4Var = (ka4) view.getParent();
                TLRPC.StickerSetCovered stickerSet = ka4Var.getStickerSet();
                if (stickerSet != null && w7bVar.h.indexOfKey(stickerSet.set.id) < 0 && longSparseArray.indexOfKey(stickerSet.set.id) < 0) {
                    if (ka4Var.r) {
                        longSparseArray.put(stickerSet.set.id, stickerSet);
                        w7bVar.e.a.h(ka4Var.getStickerSet());
                        break;
                    } else {
                        w7bVar.F(stickerSet, ka4Var);
                        break;
                    }
                }
                break;
            case 14:
                ((ibb) obj).onBackPressed();
                break;
            case 15:
                sbb sbbVar = (sbb) obj;
                sbbVar.onClick(sbbVar.b);
                break;
            case 16:
                hcb hcbVar = (hcb) ((j18) obj).h;
                if (hcbVar != null) {
                    hcbVar.run();
                    break;
                }
                break;
            case 17:
                ueb uebVar = (ueb) obj;
                uebVar.b.u1.animate().alpha(0.0f).setDuration(150L).setListener(new efb(uebVar, b2)).start();
                break;
            case 18:
                ((skb) obj).dismiss();
                break;
            case 19:
                trb trbVar = (trb) obj;
                rha.D0 = !rha.D0;
                SharedPreferences.Editor edit = ye7.f1().edit();
                edit.putBoolean("compactMode", rha.D0);
                edit.apply();
                brb.j(false, false);
                trbVar.c.setChecked(rha.D0);
                vtb vtbVar = trbVar.a;
                for (bd2 bd2Var : vtbVar.getCells()) {
                    bd2Var.getMessageObject().S1 = false;
                    bd2Var.J1();
                    bd2Var.requestLayout();
                }
                vtbVar.invalidate();
                op7.e().k(op7.C4, new Object[0]);
                break;
            case 20:
                f0 f0Var = ((h0) obj).b;
                f0Var.setText("");
                hm.E3(f0Var);
                break;
            case 21:
                ((lwb) obj).b(true);
                break;
            case 22:
                ((lwb) ((bo0) obj).c).b(true);
                break;
            case 23:
                b0c b0cVar = (b0c) obj;
                ArrayList arrayList = b0cVar.f;
                HashSet hashSet = b0cVar.x;
                if (!hashSet.isEmpty()) {
                    TLRPC.User Y1 = b0cVar.getMessagesController().Y1(Long.valueOf(b0cVar.getUserConfig().e()));
                    ArrayList arrayList2 = new ArrayList();
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        if (hashSet.contains(Long.valueOf(((TLRPC.Chat) arrayList.get(i3)).id))) {
                            arrayList2.add((TLRPC.Chat) arrayList.get(i3));
                        }
                    }
                    for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                        TLRPC.Chat chat2 = (TLRPC.Chat) arrayList2.get(i4);
                        b0cVar.getMessagesController().b4(chat2, false);
                        b0cVar.getMessagesController().d0(chat2.id, Y1);
                    }
                    b0cVar.finishFragment();
                    break;
                }
                break;
            case 24:
                ((r0c) obj).b.getImageReceiver().w0(false);
                break;
            case 25:
                ((s6c) obj).dismiss();
                break;
            case 26:
                zv1 zv1Var = ((at1) obj).E;
                if (zv1Var.getUserConfig().p() || ((chat = zv1Var.e) != null && chat.autotranslation)) {
                    zv1Var.getMessagesController().j4.K(zv1Var.a(), !r8.A(r0));
                } else {
                    i = ((e) zv1Var).currentAccount;
                    ye7.t1(i).X3.edit().putInt("dialog_show_translate_count" + zv1Var.a(), 14).commit();
                    zv1Var.showDialog(new jn8((e) zv1Var, 13, false));
                }
                zv1Var.Ad(true);
                break;
            case 27:
                m11.w((Activity) obj, "https://fragment.com/", false);
                break;
            case 28:
                ((xsc) obj).dismiss();
                break;
            default:
                evc evcVar = (evc) obj;
                if (!evcVar.y && evcVar.r && !evcVar.h.b()) {
                    evcVar.h.setProgress(0.0f);
                    evcVar.h.d();
                    break;
                }
                break;
        }
    }
}
