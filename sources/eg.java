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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eg implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ KeyEvent.Callback b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ eg(Calendar calendar, ev7 ev7Var, tn0 tn0Var, un0 un0Var, po0 po0Var, rfd rfdVar) {
        this.a = (byte) 3;
        this.c = calendar;
        this.b = ev7Var;
        this.e = tn0Var;
        this.f = un0Var;
        this.h = po0Var;
        this.d = rfdVar;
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
                ev7 ev7Var = (ev7) callback;
                mi miVar = (mi) obj5;
                oi oiVar = (oi) obj4;
                Calendar calendar = (Calendar) obj3;
                oj ojVar = (oj) obj2;
                rfd rfdVar = (rfd) obj;
                boolean g = qj.g(null, null, 0L, 0L, 0, ev7Var, miVar, oiVar);
                calendar.setTimeInMillis(System.currentTimeMillis());
                calendar.add(6, ev7Var.getValue());
                calendar.set(11, miVar.getValue());
                calendar.set(12, oiVar.getValue());
                if (g) {
                    calendar.set(13, 0);
                    calendar.set(14, 0);
                }
                ojVar.y((int) (calendar.getTimeInMillis() / 1000), 0, true);
                ((ky0) rfdVar.a).w0.run();
                break;
            case 1:
                ev7 ev7Var2 = (ev7) callback;
                vi viVar = (vi) obj5;
                wi wiVar = (wi) obj4;
                Calendar calendar2 = (Calendar) obj3;
                j2a j2aVar = (j2a) obj2;
                rfd rfdVar2 = (rfd) obj;
                boolean g2 = qj.g(null, null, 0L, 0L, 0, ev7Var2, viVar, wiVar);
                calendar2.setTimeInMillis(System.currentTimeMillis());
                calendar2.add(6, ev7Var2.getValue());
                calendar2.set(11, viVar.getValue());
                calendar2.set(12, wiVar.getValue());
                if (g2) {
                    calendar2.set(13, 0);
                    calendar2.set(14, 0);
                }
                int timeInMillis = (int) (calendar2.getTimeInMillis() / 1000);
                m5a m5aVar = (m5a) j2aVar.b;
                ((boolean[]) j2aVar.c)[0] = true;
                m5aVar.c(Integer.valueOf(timeInMillis));
                ((ky0) rfdVar2.a).w0.run();
                break;
            case 2:
                ev7 ev7Var3 = (ev7) callback;
                ev7 ev7Var4 = (ev7) obj5;
                ev7 ev7Var5 = (ev7) obj4;
                Calendar calendar3 = (Calendar) obj3;
                qj.b(ev7Var3, ev7Var4, ev7Var5);
                calendar3.set(1, ev7Var5.getValue());
                calendar3.set(2, ev7Var4.getValue());
                calendar3.set(5, ev7Var3.getValue());
                calendar3.set(12, 0);
                calendar3.set(11, 0);
                calendar3.set(13, 0);
                ((hj7) obj2).a((int) (calendar3.getTimeInMillis() / 1000));
                ((ky0) ((rfd) obj).a).w0.run();
                break;
            case 3:
                Calendar calendar4 = (Calendar) obj3;
                calendar4.setTimeInMillis((((ev7) callback).getValue() * 86400000) + System.currentTimeMillis());
                calendar4.set(11, ((tn0) obj5).getValue());
                calendar4.set(12, ((un0) obj4).getValue() * 5);
                ((po0) obj2).y((int) (calendar4.getTimeInMillis() / 1000), 0, true);
                ((ky0) ((rfd) obj).a).w0.run();
                break;
            case 4:
                mab mabVar = (mab) callback;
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
                            if (!mabVar.g2) {
                                ol.A3(editTextBoldCursor);
                                try {
                                    editTextBoldCursor.performHapticFeedback(3, 2);
                                } catch (Exception unused) {
                                }
                            }
                            ol.u1(editTextBoldCursor);
                            cda B = cda.B(mabVar.a);
                            String str = mabVar.h2;
                            String str2 = mabVar.e2;
                            String str3 = mabVar.Q1;
                            ArrayList arrayList = mabVar.O1;
                            x9b x9bVar = new x9b(mabVar);
                            if (B.G.get(str2) != null) {
                                x9bVar.a(null);
                            } else {
                                new Thread(new c7a((Object) B, (Object) str, (Object) str2, (Object) str3, (Object) arrayList, (Object) x9bVar, (byte) 1)).start();
                            }
                            alertDialog$Builder.a.M0.run();
                            mabVar.dismiss();
                            break;
                        }
                    } else {
                        iArr[0] = 1;
                        TLRPC.TL_stickers_suggestShortName tL_stickers_suggestShortName = new TLRPC.TL_stickers_suggestShortName();
                        String obj6 = editTextBoldCursor.getText().toString();
                        mabVar.h2 = obj6;
                        tL_stickers_suggestShortName.title = obj6;
                        ConnectionsManager.getInstance(mabVar.a).sendRequest(tL_stickers_suggestShortName, new fo0((Object) mabVar, (Object) editTextBoldCursor, (Object) textView, (Object) textView2, (Object) iArr, (byte) 19));
                        break;
                    }
                }
                break;
            default:
                ky0 ky0Var = (ky0) callback;
                ArrayList arrayList2 = (ArrayList) obj4;
                int[] iArr2 = (int[]) obj3;
                oc0 oc0Var = (oc0) obj2;
                af0 af0Var = (af0) obj;
                by5 I = by5.I(ky0Var.c, ky0Var.H0, (FrameLayout) obj5);
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj7 = arrayList2.get(i2);
                    i2++;
                    int intValue = ((Integer) obj7).intValue();
                    TLRPC.User f = xgc.h(intValue).f();
                    if (f != null) {
                        I.d(intValue, iArr2[0] == intValue, new xpb(iArr2, intValue, oc0Var, f, af0Var, (byte) 2));
                    }
                }
                I.t = false;
                I.j0 = true;
                I.s = (short) 0;
                I.i = (byte) 3;
                I.d0(-ol.M(8.0f), -ol.M(8.0f));
                I.c0();
                break;
        }
    }

    public /* synthetic */ eg(KeyEvent.Callback callback, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = callback;
        this.e = obj;
        this.f = obj2;
        this.c = obj3;
        this.h = obj4;
        this.d = obj5;
    }
}
