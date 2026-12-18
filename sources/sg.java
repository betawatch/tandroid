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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sg implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ KeyEvent.Callback b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ sg(Calendar calendar, s48 s48Var, vo0 vo0Var, wo0 wo0Var, rp0 rp0Var, sud sudVar) {
        this.a = (byte) 3;
        this.c = calendar;
        this.b = s48Var;
        this.e = vo0Var;
        this.f = wo0Var;
        this.h = rp0Var;
        this.d = sudVar;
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
                s48 s48Var = (s48) callback;
                aj ajVar = (aj) obj5;
                cj cjVar = (cj) obj4;
                Calendar calendar = (Calendar) obj3;
                ck ckVar = (ck) obj2;
                sud sudVar = (sud) obj;
                boolean g = ek.g(null, null, 0L, 0L, 0, s48Var, ajVar, cjVar);
                calendar.setTimeInMillis(System.currentTimeMillis());
                calendar.add(6, s48Var.getValue());
                calendar.set(11, ajVar.getValue());
                calendar.set(12, cjVar.getValue());
                if (g) {
                    calendar.set(13, 0);
                    calendar.set(14, 0);
                }
                ckVar.B((int) (calendar.getTimeInMillis() / 1000), 0, true);
                ((jz0) sudVar.b).z0.run();
                break;
            case 1:
                s48 s48Var2 = (s48) callback;
                jj jjVar = (jj) obj5;
                kj kjVar = (kj) obj4;
                Calendar calendar2 = (Calendar) obj3;
                g8a g8aVar = (g8a) obj2;
                sud sudVar2 = (sud) obj;
                boolean g2 = ek.g(null, null, 0L, 0L, 0, s48Var2, jjVar, kjVar);
                calendar2.setTimeInMillis(System.currentTimeMillis());
                calendar2.add(6, s48Var2.getValue());
                calendar2.set(11, jjVar.getValue());
                calendar2.set(12, kjVar.getValue());
                if (g2) {
                    calendar2.set(13, 0);
                    calendar2.set(14, 0);
                }
                int timeInMillis = (int) (calendar2.getTimeInMillis() / 1000);
                xga xgaVar = (xga) g8aVar.b;
                ((boolean[]) g8aVar.c)[0] = true;
                xgaVar.c(Integer.valueOf(timeInMillis));
                ((jz0) sudVar2.b).z0.run();
                break;
            case 2:
                s48 s48Var3 = (s48) callback;
                s48 s48Var4 = (s48) obj5;
                s48 s48Var5 = (s48) obj4;
                Calendar calendar3 = (Calendar) obj3;
                ek.b(s48Var3, s48Var4, s48Var5);
                calendar3.set(1, s48Var5.getValue());
                calendar3.set(2, s48Var4.getValue());
                calendar3.set(5, s48Var3.getValue());
                calendar3.set(12, 0);
                calendar3.set(11, 0);
                calendar3.set(13, 0);
                ((lr7) obj2).a((int) (calendar3.getTimeInMillis() / 1000));
                ((jz0) ((sud) obj).b).z0.run();
                break;
            case 3:
                Calendar calendar4 = (Calendar) obj3;
                calendar4.setTimeInMillis((((s48) callback).getValue() * 86400000) + System.currentTimeMillis());
                calendar4.set(11, ((vo0) obj5).getValue());
                calendar4.set(12, ((wo0) obj4).getValue() * 5);
                ((rp0) obj2).B((int) (calendar4.getTimeInMillis() / 1000), 0, true);
                ((jz0) ((sud) obj).b).z0.run();
                break;
            case 4:
                lmb lmbVar = (lmb) callback;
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
                            if (!lmbVar.j2) {
                                cm.C3(editTextBoldCursor);
                                try {
                                    editTextBoldCursor.performHapticFeedback(3, 2);
                                } catch (Exception unused) {
                                }
                            }
                            cm.w1(editTextBoldCursor);
                            noa B = noa.B(lmbVar.a);
                            String str = lmbVar.k2;
                            String str2 = lmbVar.h2;
                            String str3 = lmbVar.T1;
                            ArrayList arrayList = lmbVar.R1;
                            wlb wlbVar = new wlb(lmbVar);
                            if (B.J.get(str2) != null) {
                                wlbVar.a(null);
                            } else {
                                new Thread(new aaa(B, str, str2, str3, arrayList, wlbVar)).start();
                            }
                            alertDialog$Builder.a.M0.run();
                            lmbVar.dismiss();
                            break;
                        }
                    } else {
                        iArr[0] = 1;
                        TLRPC.TL_stickers_suggestShortName tL_stickers_suggestShortName = new TLRPC.TL_stickers_suggestShortName();
                        String obj6 = editTextBoldCursor.getText().toString();
                        lmbVar.k2 = obj6;
                        tL_stickers_suggestShortName.title = obj6;
                        ConnectionsManager.getInstance(lmbVar.a).sendRequest(tL_stickers_suggestShortName, new hp0((Object) lmbVar, (Object) editTextBoldCursor, (Object) textView, (Object) textView2, (Object) iArr, (byte) 19));
                        break;
                    }
                }
                break;
            default:
                jz0 jz0Var = (jz0) callback;
                ArrayList arrayList2 = (ArrayList) obj4;
                int[] iArr2 = (int[]) obj3;
                ld0 ld0Var = (ld0) obj2;
                xf0 xf0Var = (xf0) obj;
                y56 I = y56.I(jz0Var.c, jz0Var.K0, (FrameLayout) obj5);
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj7 = arrayList2.get(i2);
                    i2++;
                    int intValue = ((Integer) obj7).intValue();
                    TLRPC.User f = ztc.h(intValue).f();
                    if (f != null) {
                        I.d(intValue, iArr2[0] == intValue, new dpb(iArr2, intValue, ld0Var, f, xf0Var, (byte) 3));
                    }
                }
                I.t = false;
                I.q0 = true;
                I.s = (short) 0;
                I.i = (byte) 3;
                I.d0(-cm.M(8.0f), -cm.M(8.0f));
                I.c0();
                break;
        }
    }

    public /* synthetic */ sg(KeyEvent.Callback callback, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = callback;
        this.e = obj;
        this.f = obj2;
        this.c = obj3;
        this.h = obj4;
        this.d = obj5;
    }
}
