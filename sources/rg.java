// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Calendar;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rg implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ KeyEvent.Callback b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ rg(Calendar calendar, oy7 oy7Var, fo0 fo0Var, go0 go0Var, bp0 bp0Var, akd akdVar) {
        this.a = (byte) 3;
        this.c = calendar;
        this.b = oy7Var;
        this.e = fo0Var;
        this.f = go0Var;
        this.h = bp0Var;
        this.d = akdVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.h;
        Object obj3 = this.c;
        Object obj4 = this.f;
        Object obj5 = this.e;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                oy7 oy7Var = (oy7) callback;
                zi ziVar = (zi) obj5;
                bj bjVar = (bj) obj4;
                Calendar calendar = (Calendar) obj3;
                bk bkVar = (bk) obj2;
                akd akdVar = (akd) obj;
                boolean g = dk.g(null, null, 0L, 0L, 0, oy7Var, ziVar, bjVar);
                calendar.setTimeInMillis(System.currentTimeMillis());
                calendar.add(6, oy7Var.getValue());
                calendar.set(11, ziVar.getValue());
                calendar.set(12, bjVar.getValue());
                if (g) {
                    calendar.set(13, 0);
                    calendar.set(14, 0);
                }
                bkVar.H((int) (calendar.getTimeInMillis() / 1000), 0, true);
                ((vy0) akdVar.a).w0.run();
                break;
            case 1:
                oy7 oy7Var2 = (oy7) callback;
                ij ijVar = (ij) obj5;
                jj jjVar = (jj) obj4;
                Calendar calendar2 = (Calendar) obj3;
                x0a x0aVar = (x0a) obj2;
                akd akdVar2 = (akd) obj;
                boolean g2 = dk.g(null, null, 0L, 0L, 0, oy7Var2, ijVar, jjVar);
                calendar2.setTimeInMillis(System.currentTimeMillis());
                calendar2.add(6, oy7Var2.getValue());
                calendar2.set(11, ijVar.getValue());
                calendar2.set(12, jjVar.getValue());
                if (g2) {
                    calendar2.set(13, 0);
                    calendar2.set(14, 0);
                }
                int timeInMillis = (int) (calendar2.getTimeInMillis() / 1000);
                a9a a9aVar = (a9a) x0aVar.b;
                ((boolean[]) x0aVar.c)[0] = true;
                a9aVar.c(Integer.valueOf(timeInMillis));
                ((vy0) akdVar2.a).w0.run();
                break;
            case 2:
                oy7 oy7Var3 = (oy7) callback;
                oy7 oy7Var4 = (oy7) obj5;
                oy7 oy7Var5 = (oy7) obj4;
                Calendar calendar3 = (Calendar) obj3;
                dk.b(oy7Var3, oy7Var4, oy7Var5);
                calendar3.set(1, oy7Var5.getValue());
                calendar3.set(2, oy7Var4.getValue());
                calendar3.set(5, oy7Var3.getValue());
                calendar3.set(12, 0);
                calendar3.set(11, 0);
                calendar3.set(13, 0);
                ((sl7) obj2).a((int) (calendar3.getTimeInMillis() / 1000));
                ((vy0) ((akd) obj).a).w0.run();
                break;
            case 3:
                Calendar calendar4 = (Calendar) obj3;
                calendar4.setTimeInMillis((((oy7) callback).getValue() * 86400000) + System.currentTimeMillis());
                calendar4.set(11, ((fo0) obj5).getValue());
                calendar4.set(12, ((go0) obj4).getValue() * 5);
                ((bp0) obj2).H((int) (calendar4.getTimeInMillis() / 1000), 0, true);
                ((vy0) ((akd) obj).a).w0.run();
                break;
            case 4:
                peb pebVar = (peb) callback;
                int[] iArr = (int[]) obj5;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj4;
                TextView textView = (TextView) obj3;
                TextView textView2 = (TextView) obj2;
                AlertDialog$Builder alertDialog$Builder = (AlertDialog$Builder) obj;
                int i = iArr[0];
                if (i != 1) {
                    if (i != 0) {
                        if (i == 2) {
                            iArr[0] = 3;
                            if (!pebVar.g2) {
                                bm.C3(editTextBoldCursor);
                                try {
                                    editTextBoldCursor.performHapticFeedback(3, 2);
                                } catch (Exception unused) {
                                }
                            }
                            bm.w1(editTextBoldCursor);
                            qga B = qga.B(pebVar.a);
                            String str = pebVar.h2;
                            String str2 = pebVar.e2;
                            String str3 = pebVar.Q1;
                            ArrayList arrayList = pebVar.O1;
                            beb bebVar = new beb(pebVar);
                            if (B.G.get(str2) != null) {
                                bebVar.a(null);
                            } else {
                                new Thread(new p6a((Object) B, (Object) str, (Object) str2, (Object) str3, (Object) arrayList, (Object) bebVar, (byte) 2)).start();
                            }
                            alertDialog$Builder.a.J0.run();
                            pebVar.dismiss();
                            break;
                        }
                    } else {
                        iArr[0] = 1;
                        TLRPC.TL_stickers_suggestShortName tL_stickers_suggestShortName = new TLRPC.TL_stickers_suggestShortName();
                        String obj6 = editTextBoldCursor.getText().toString();
                        pebVar.h2 = obj6;
                        tL_stickers_suggestShortName.title = obj6;
                        ConnectionsManager.getInstance(pebVar.a).sendRequest(tL_stickers_suggestShortName, new ro0((Object) pebVar, (Object) editTextBoldCursor, (Object) textView, (Object) textView2, (Object) iArr, (byte) 19));
                        break;
                    }
                }
                break;
            default:
                vy0 vy0Var = (vy0) callback;
                ArrayList arrayList2 = (ArrayList) obj4;
                int[] iArr2 = (int[]) obj3;
                ad0 ad0Var = (ad0) obj2;
                mf0 mf0Var = (mf0) obj;
                s06 I = s06.I(vy0Var.c, vy0Var.H0, (FrameLayout) obj5);
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj7 = arrayList2.get(i2);
                    i2++;
                    int intValue = ((Integer) obj7).intValue();
                    TLRPC.User f = dlc.h(intValue).f();
                    if (f != null) {
                        I.d(intValue, iArr2[0] == intValue, new dub(iArr2, intValue, ad0Var, f, mf0Var, (byte) 2));
                    }
                }
                I.t = false;
                I.q0 = true;
                I.s = (short) 0;
                I.i = (byte) 3;
                I.d0(-bm.M(8.0f), -bm.M(8.0f));
                I.c0();
                break;
        }
    }

    public /* synthetic */ rg(KeyEvent.Callback callback, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = callback;
        this.e = obj;
        this.f = obj2;
        this.c = obj3;
        this.h = obj4;
        this.d = obj5;
    }
}
