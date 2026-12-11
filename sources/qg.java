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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class qg implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ KeyEvent.Callback b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ qg(Calendar calendar, ox7 ox7Var, fo0 fo0Var, go0 go0Var, bp0 bp0Var, xhd xhdVar) {
        this.a = (byte) 3;
        this.c = calendar;
        this.b = ox7Var;
        this.e = fo0Var;
        this.f = go0Var;
        this.h = bp0Var;
        this.d = xhdVar;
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
                ox7 ox7Var = (ox7) callback;
                yi yiVar = (yi) obj5;
                aj ajVar = (aj) obj4;
                Calendar calendar = (Calendar) obj3;
                ak akVar = (ak) obj2;
                xhd xhdVar = (xhd) obj;
                boolean g = ck.g(null, null, 0L, 0L, 0, ox7Var, yiVar, ajVar);
                calendar.setTimeInMillis(System.currentTimeMillis());
                calendar.add(6, ox7Var.getValue());
                calendar.set(11, yiVar.getValue());
                calendar.set(12, ajVar.getValue());
                if (g) {
                    calendar.set(13, 0);
                    calendar.set(14, 0);
                }
                akVar.s((int) (calendar.getTimeInMillis() / 1000), 0, true);
                ((vy0) xhdVar.a).w0.run();
                break;
            case 1:
                ox7 ox7Var2 = (ox7) callback;
                hj hjVar = (hj) obj5;
                ij ijVar = (ij) obj4;
                Calendar calendar2 = (Calendar) obj3;
                n4a n4aVar = (n4a) obj2;
                xhd xhdVar2 = (xhd) obj;
                boolean g2 = ck.g(null, null, 0L, 0L, 0, ox7Var2, hjVar, ijVar);
                calendar2.setTimeInMillis(System.currentTimeMillis());
                calendar2.add(6, ox7Var2.getValue());
                calendar2.set(11, hjVar.getValue());
                calendar2.set(12, ijVar.getValue());
                if (g2) {
                    calendar2.set(13, 0);
                    calendar2.set(14, 0);
                }
                int timeInMillis = (int) (calendar2.getTimeInMillis() / 1000);
                t7a t7aVar = (t7a) n4aVar.b;
                ((boolean[]) n4aVar.c)[0] = true;
                t7aVar.c(Integer.valueOf(timeInMillis));
                ((vy0) xhdVar2.a).w0.run();
                break;
            case 2:
                ox7 ox7Var3 = (ox7) callback;
                ox7 ox7Var4 = (ox7) obj5;
                ox7 ox7Var5 = (ox7) obj4;
                Calendar calendar3 = (Calendar) obj3;
                ck.b(ox7Var3, ox7Var4, ox7Var5);
                calendar3.set(1, ox7Var5.getValue());
                calendar3.set(2, ox7Var4.getValue());
                calendar3.set(5, ox7Var3.getValue());
                calendar3.set(12, 0);
                calendar3.set(11, 0);
                calendar3.set(13, 0);
                ((sk7) obj2).a((int) (calendar3.getTimeInMillis() / 1000));
                ((vy0) ((xhd) obj).a).w0.run();
                break;
            case 3:
                Calendar calendar4 = (Calendar) obj3;
                calendar4.setTimeInMillis((((ox7) callback).getValue() * 86400000) + System.currentTimeMillis());
                calendar4.set(11, ((fo0) obj5).getValue());
                calendar4.set(12, ((go0) obj4).getValue() * 5);
                ((bp0) obj2).s((int) (calendar4.getTimeInMillis() / 1000), 0, true);
                ((vy0) ((xhd) obj).a).w0.run();
                break;
            case 4:
                adb adbVar = (adb) callback;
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
                            if (!adbVar.g2) {
                                am.C3(editTextBoldCursor);
                                try {
                                    editTextBoldCursor.performHapticFeedback(3, 2);
                                } catch (Exception unused) {
                                }
                            }
                            am.w1(editTextBoldCursor);
                            ifa B = ifa.B(adbVar.a);
                            String str = adbVar.h2;
                            String str2 = adbVar.e2;
                            String str3 = adbVar.Q1;
                            ArrayList arrayList = adbVar.O1;
                            lcb lcbVar = new lcb(adbVar);
                            if (B.G.get(str2) != null) {
                                lcbVar.a(null);
                            } else {
                                new Thread(new i5a((Object) B, (Object) str, (Object) str2, (Object) str3, (Object) arrayList, (Object) lcbVar, (byte) 2)).start();
                            }
                            alertDialog$Builder.a.J0.run();
                            adbVar.dismiss();
                            break;
                        }
                    } else {
                        iArr[0] = 1;
                        TLRPC.TL_stickers_suggestShortName tL_stickers_suggestShortName = new TLRPC.TL_stickers_suggestShortName();
                        String obj6 = editTextBoldCursor.getText().toString();
                        adbVar.h2 = obj6;
                        tL_stickers_suggestShortName.title = obj6;
                        ConnectionsManager.getInstance(adbVar.a).sendRequest(tL_stickers_suggestShortName, new ro0((Object) adbVar, (Object) editTextBoldCursor, (Object) textView, (Object) textView2, (Object) iArr, (byte) 19));
                        break;
                    }
                }
                break;
            default:
                vy0 vy0Var = (vy0) callback;
                ArrayList arrayList2 = (ArrayList) obj4;
                int[] iArr2 = (int[]) obj3;
                zc0 zc0Var = (zc0) obj2;
                lf0 lf0Var = (lf0) obj;
                uz5 I = uz5.I(vy0Var.c, vy0Var.H0, (FrameLayout) obj5);
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj7 = arrayList2.get(i2);
                    i2++;
                    int intValue = ((Integer) obj7).intValue();
                    TLRPC.User f = djc.h(intValue).f();
                    if (f != null) {
                        I.d(intValue, iArr2[0] == intValue, new jsb(iArr2, intValue, zc0Var, f, lf0Var, (byte) 2));
                    }
                }
                I.t = false;
                I.q0 = true;
                I.s = (short) 0;
                I.i = (byte) 3;
                I.d0(-am.M(8.0f), -am.M(8.0f));
                I.c0();
                break;
        }
    }

    public /* synthetic */ qg(KeyEvent.Callback callback, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = callback;
        this.e = obj;
        this.f = obj2;
        this.c = obj3;
        this.h = obj4;
        this.d = obj5;
    }
}
