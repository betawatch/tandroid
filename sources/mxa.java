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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mxa implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mxa(Object obj, byte b) {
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
                ((lxa) obj).run();
                break;
            case 1:
                ((lxa) obj).run();
                break;
            case 2:
                bza bzaVar = (bza) obj;
                new c4b(bzaVar.b, bzaVar.g).show();
                break;
            case 3:
                ((uza) obj).dismiss();
                break;
            case 4:
                ((p2b) obj).run();
                break;
            case 5:
                if (((a4b) ((or0) obj).d).e > 0 && (Q = LaunchActivity.Q()) != null) {
                    lg0 lg0Var = new lg0();
                    lg0Var.a = true;
                    Q.showAsSheet(new l4b(), lg0Var);
                    break;
                }
                break;
            case 6:
                ((f7b) obj).dismiss();
                e Q2 = LaunchActivity.Q();
                if (Q2 != null) {
                    Q2.showDialog(new np8(Q2, 14, false));
                    break;
                }
                break;
            case 7:
                ((z7b) obj).b.getImageReceiver().w0(false);
                break;
            case 8:
                gl.e3((w0a) obj, 100L);
                break;
            case 9:
                q8b q8bVar = (q8b) obj;
                TextView textView = q8bVar.F;
                TextView textView2 = q8bVar.E;
                ep8 ep8Var = q8bVar.G;
                if (ep8Var.getVisibility() != 0 || !ep8Var.w.isEnabled()) {
                    if (textView2.getVisibility() == 0 && textView2.isEnabled()) {
                        textView2.performClick();
                        break;
                    } else if (textView.getVisibility() == 0 && textView.isEnabled()) {
                        textView.performClick();
                        break;
                    }
                } else {
                    ep8Var.performClick();
                    break;
                }
                break;
            case 10:
                aab aabVar = (aab) obj;
                LongSparseArray longSparseArray = aabVar.n;
                oa4 oa4Var = (oa4) view.getParent();
                TLRPC.StickerSetCovered stickerSet = oa4Var.getStickerSet();
                if (stickerSet != null && aabVar.h.indexOfKey(stickerSet.set.id) < 0 && longSparseArray.indexOfKey(stickerSet.set.id) < 0) {
                    if (oa4Var.r) {
                        longSparseArray.put(stickerSet.set.id, stickerSet);
                        aabVar.e.a.h(oa4Var.getStickerSet());
                        break;
                    } else {
                        aabVar.F(stickerSet, oa4Var);
                        break;
                    }
                }
                break;
            case 11:
                ((ldb) obj).onBackPressed();
                break;
            case 12:
                vdb vdbVar = (vdb) obj;
                vdbVar.onClick(vdbVar.b);
                break;
            case 13:
                jeb jebVar = (jeb) ((j38) obj).h;
                if (jebVar != null) {
                    jebVar.run();
                    break;
                }
                break;
            case 14:
                wgb wgbVar = (wgb) obj;
                wgbVar.b.u1.animate().alpha(0.0f).setDuration(150L).setListener(new ghb(wgbVar, b2)).start();
                break;
            case 15:
                ((umb) obj).dismiss();
                break;
            case 16:
                ttb ttbVar = (ttb) obj;
                vja.D0 = !vja.D0;
                SharedPreferences.Editor edit = fg7.e1().edit();
                edit.putBoolean("compactMode", vja.D0);
                edit.apply();
                ctb.j(false, false);
                ttbVar.c.setChecked(vja.D0);
                vvb vvbVar = ttbVar.a;
                for (yc2 yc2Var : vvbVar.getCells()) {
                    yc2Var.getMessageObject().S1 = false;
                    yc2Var.J1();
                    yc2Var.requestLayout();
                }
                vvbVar.invalidate();
                nr7.e().k(nr7.C4, new Object[0]);
                break;
            case 17:
                f0 f0Var = ((h0) obj).b;
                f0Var.setText("");
                gl.F3(f0Var);
                break;
            case 18:
                ((oyb) obj).b(true);
                break;
            case 19:
                ((oyb) ((mn0) obj).c).b(true);
                break;
            case 20:
                f2c f2cVar = (f2c) obj;
                ArrayList arrayList = f2cVar.f;
                HashSet hashSet = f2cVar.x;
                if (!hashSet.isEmpty()) {
                    TLRPC.User X1 = f2cVar.getMessagesController().X1(Long.valueOf(f2cVar.getUserConfig().e()));
                    ArrayList arrayList2 = new ArrayList();
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        if (hashSet.contains(Long.valueOf(((TLRPC.Chat) arrayList.get(i2)).id))) {
                            arrayList2.add((TLRPC.Chat) arrayList.get(i2));
                        }
                    }
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        TLRPC.Chat chat2 = (TLRPC.Chat) arrayList2.get(i3);
                        f2cVar.getMessagesController().a4(chat2, false);
                        f2cVar.getMessagesController().d0(chat2.id, X1);
                    }
                    f2cVar.finishFragment();
                    break;
                }
                break;
            case 21:
                ((u2c) obj).b.getImageReceiver().w0(false);
                break;
            case 22:
                ((u8c) obj).dismiss();
                break;
            case 23:
                ov1 ov1Var = ((ns1) obj).E;
                if (ov1Var.getUserConfig().p() || ((chat = ov1Var.e) != null && chat.autotranslation)) {
                    ov1Var.getMessagesController().j4.K(ov1Var.a(), !r8.A(r0));
                } else {
                    i = ((e) ov1Var).currentAccount;
                    fg7.s1(i).X3.edit().putInt("dialog_show_translate_count" + ov1Var.a(), 14).commit();
                    ov1Var.showDialog(new np8((e) ov1Var, 13, false));
                }
                ov1Var.xd(true);
                break;
            case 24:
                y01.w((Activity) obj, "https://fragment.com/", false);
                break;
            case 25:
                ((avc) obj).dismiss();
                break;
            case 26:
                ixc ixcVar = (ixc) obj;
                if (!ixcVar.y && ixcVar.r && !ixcVar.h.b()) {
                    ixcVar.h.setProgress(0.0f);
                    ixcVar.h.d();
                    break;
                }
                break;
            case 27:
                ((wyc) obj).b(!r7.E);
                break;
            case 28:
                izc izcVar = ((mzc) obj).c;
                izcVar.requestFocus();
                gl.F3(izcVar);
                break;
            default:
                ((juc) obj).run();
                break;
        }
    }
}
