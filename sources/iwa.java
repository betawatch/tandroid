// default package

import android.app.Activity;
import android.content.SharedPreferences;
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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iwa implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ iwa(Object obj, byte b) {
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
                ((hwa) obj).run();
                break;
            case 1:
                ((hwa) obj).run();
                break;
            case 2:
                xxa xxaVar = (xxa) obj;
                new y2b(xxaVar.b, xxaVar.g).show();
                break;
            case 3:
                ((qya) obj).dismiss();
                break;
            case 4:
                ((l1b) obj).run();
                break;
            case 5:
                if (((w2b) ((dr0) obj).d).e > 0 && (Q = LaunchActivity.Q()) != null) {
                    bg0 bg0Var = new bg0();
                    bg0Var.a = true;
                    Q.showAsSheet(new h3b(), bg0Var);
                    break;
                }
                break;
            case 6:
                ((a6b) obj).dismiss();
                e Q2 = LaunchActivity.Q();
                if (Q2 != null) {
                    Q2.showDialog(new io8(Q2, 14, false));
                    break;
                }
                break;
            case 7:
                ((u6b) obj).b.getImageReceiver().w0(false);
                break;
            case 8:
                hl.e3((q0a) obj, 100L);
                break;
            case 9:
                l7b l7bVar = (l7b) obj;
                TextView textView = l7bVar.F;
                TextView textView2 = l7bVar.E;
                zn8 zn8Var = l7bVar.G;
                if (zn8Var.getVisibility() != 0 || !zn8Var.w.isEnabled()) {
                    if (textView2.getVisibility() == 0 && textView2.isEnabled()) {
                        textView2.performClick();
                        break;
                    } else if (textView.getVisibility() == 0 && textView.isEnabled()) {
                        textView.performClick();
                        break;
                    }
                } else {
                    zn8Var.performClick();
                    break;
                }
                break;
            case 10:
                w8b w8bVar = (w8b) obj;
                LongSparseArray longSparseArray = w8bVar.n;
                s94 s94Var = (s94) view.getParent();
                TLRPC.StickerSetCovered stickerSet = s94Var.getStickerSet();
                if (stickerSet != null && w8bVar.h.indexOfKey(stickerSet.set.id) < 0 && longSparseArray.indexOfKey(stickerSet.set.id) < 0) {
                    if (s94Var.r) {
                        longSparseArray.put(stickerSet.set.id, stickerSet);
                        w8bVar.e.a.h(s94Var.getStickerSet());
                        break;
                    } else {
                        w8bVar.F(stickerSet, s94Var);
                        break;
                    }
                }
                break;
            case 11:
                ((icb) obj).onBackPressed();
                break;
            case 12:
                scb scbVar = (scb) obj;
                scbVar.onClick(scbVar.b);
                break;
            case 13:
                gdb gdbVar = (gdb) ((f28) obj).h;
                if (gdbVar != null) {
                    gdbVar.run();
                    break;
                }
                break;
            case 14:
                sfb sfbVar = (sfb) obj;
                sfbVar.b.u1.animate().alpha(0.0f).setDuration(150L).setListener(new cgb(sfbVar, b2)).start();
                break;
            case 15:
                ((plb) obj).dismiss();
                break;
            case 16:
                osb osbVar = (osb) obj;
                qia.D0 = !qia.D0;
                SharedPreferences.Editor edit = ef7.e1().edit();
                edit.putBoolean("compactMode", qia.D0);
                edit.apply();
                xrb.j(false, false);
                osbVar.c.setChecked(qia.D0);
                qub qubVar = osbVar.a;
                for (fc2 fc2Var : qubVar.getCells()) {
                    fc2Var.getMessageObject().S1 = false;
                    fc2Var.J1();
                    fc2Var.requestLayout();
                }
                qubVar.invalidate();
                lq7.e().k(lq7.C4, new Object[0]);
                break;
            case 17:
                f0 f0Var = ((h0) obj).b;
                f0Var.setText("");
                hl.F3(f0Var);
                break;
            case 18:
                ((ixb) obj).b(true);
                break;
            case 19:
                ((ixb) ((bn0) obj).c).b(true);
                break;
            case 20:
                y0c y0cVar = (y0c) obj;
                ArrayList arrayList = y0cVar.f;
                HashSet hashSet = y0cVar.x;
                if (!hashSet.isEmpty()) {
                    TLRPC.User X1 = y0cVar.getMessagesController().X1(Long.valueOf(y0cVar.getUserConfig().e()));
                    ArrayList arrayList2 = new ArrayList();
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        if (hashSet.contains(Long.valueOf(((TLRPC.Chat) arrayList.get(i2)).id))) {
                            arrayList2.add((TLRPC.Chat) arrayList.get(i2));
                        }
                    }
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        TLRPC.Chat chat2 = (TLRPC.Chat) arrayList2.get(i3);
                        y0cVar.getMessagesController().a4(chat2, false);
                        y0cVar.getMessagesController().d0(chat2.id, X1);
                    }
                    y0cVar.finishFragment();
                    break;
                }
                break;
            case 21:
                ((n1c) obj).b.getImageReceiver().w0(false);
                break;
            case 22:
                ((p7c) obj).dismiss();
                break;
            case 23:
                cv1 cv1Var = ((cs1) obj).E;
                if (cv1Var.getUserConfig().p() || ((chat = cv1Var.e) != null && chat.autotranslation)) {
                    cv1Var.getMessagesController().j4.K(cv1Var.a(), !r8.A(r0));
                } else {
                    i = ((e) cv1Var).currentAccount;
                    ef7.s1(i).X3.edit().putInt("dialog_show_translate_count" + cv1Var.a(), 14).commit();
                    cv1Var.showDialog(new io8((e) cv1Var, 13, false));
                }
                cv1Var.yd(true);
                break;
            case 24:
                n01.w((Activity) obj, "https://fragment.com/", false);
                break;
            case 25:
                ((xtc) obj).dismiss();
                break;
            case 26:
                ewc ewcVar = (ewc) obj;
                if (!ewcVar.y && ewcVar.r && !ewcVar.h.b()) {
                    ewcVar.h.setProgress(0.0f);
                    ewcVar.h.d();
                    break;
                }
                break;
            case 27:
                ((sxc) obj).b(!r7.E);
                break;
            case 28:
                eyc eycVar = ((jyc) obj).c;
                eycVar.requestFocus();
                hl.F3(eycVar);
                break;
            default:
                ((gtc) obj).run();
                break;
        }
    }
}
