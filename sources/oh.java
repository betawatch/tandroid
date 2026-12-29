// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Calendar;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class oh implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ KeyEvent.Callback b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ oh(Calendar calendar, c08 c08Var, vo0 vo0Var, wo0 wo0Var, qp0 qp0Var, j75 j75Var) {
        this.a = (byte) 3;
        this.c = calendar;
        this.b = c08Var;
        this.e = vo0Var;
        this.f = wo0Var;
        this.h = qp0Var;
        this.d = j75Var;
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
                c08 c08Var = (c08) callback;
                qj qjVar = (qj) obj5;
                sj sjVar = (sj) obj4;
                Calendar calendar = (Calendar) obj3;
                ok okVar = (ok) obj2;
                j75 j75Var = (j75) obj;
                boolean g = qk.g(null, null, 0L, 0L, 0, c08Var, qjVar, sjVar);
                calendar.setTimeInMillis(System.currentTimeMillis());
                calendar.add(6, c08Var.getValue());
                calendar.set(11, qjVar.getValue());
                calendar.set(12, sjVar.getValue());
                if (g) {
                    calendar.set(13, 0);
                    calendar.set(14, 0);
                }
                okVar.C((int) (calendar.getTimeInMillis() / 1000), 0, true);
                ((dz0) j75Var.b).z0.run();
                break;
            case 1:
                c08 c08Var2 = (c08) callback;
                yj yjVar = (yj) obj5;
                zj zjVar = (zj) obj4;
                Calendar calendar2 = (Calendar) obj3;
                hv9 hv9Var = (hv9) obj2;
                j75 j75Var2 = (j75) obj;
                boolean g2 = qk.g(null, null, 0L, 0L, 0, c08Var2, yjVar, zjVar);
                calendar2.setTimeInMillis(System.currentTimeMillis());
                calendar2.add(6, c08Var2.getValue());
                calendar2.set(11, yjVar.getValue());
                calendar2.set(12, zjVar.getValue());
                if (g2) {
                    calendar2.set(13, 0);
                    calendar2.set(14, 0);
                }
                int timeInMillis = (int) (calendar2.getTimeInMillis() / 1000);
                gaa gaaVar = (gaa) hv9Var.b;
                ((boolean[]) hv9Var.c)[0] = true;
                gaaVar.c(Integer.valueOf(timeInMillis));
                ((dz0) j75Var2.b).z0.run();
                break;
            case 2:
                c08 c08Var3 = (c08) callback;
                c08 c08Var4 = (c08) obj5;
                c08 c08Var5 = (c08) obj4;
                Calendar calendar3 = (Calendar) obj3;
                qk.b(c08Var3, c08Var4, c08Var5);
                calendar3.set(1, c08Var5.getValue());
                calendar3.set(2, c08Var4.getValue());
                calendar3.set(5, c08Var3.getValue());
                calendar3.set(12, 0);
                calendar3.set(11, 0);
                calendar3.set(13, 0);
                ((vm7) obj2).a((int) (calendar3.getTimeInMillis() / 1000));
                ((dz0) ((j75) obj).b).z0.run();
                break;
            case 3:
                Calendar calendar4 = (Calendar) obj3;
                calendar4.setTimeInMillis((((c08) callback).getValue() * 86400000) + System.currentTimeMillis());
                calendar4.set(11, ((vo0) obj5).getValue());
                calendar4.set(12, ((wo0) obj4).getValue() * 5);
                ((qp0) obj2).C((int) (calendar4.getTimeInMillis() / 1000), 0, true);
                ((dz0) ((j75) obj).b).z0.run();
                break;
            case 4:
                meb mebVar = (meb) callback;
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
                            if (!mebVar.j2) {
                                nm.E3(editTextBoldCursor);
                                try {
                                    editTextBoldCursor.performHapticFeedback(3, 2);
                                } catch (Exception unused) {
                                }
                            }
                            nm.x1(editTextBoldCursor);
                            oha B = oha.B(mebVar.a);
                            String str = mebVar.k2;
                            String str2 = mebVar.h2;
                            String str3 = mebVar.T1;
                            ArrayList arrayList = mebVar.R1;
                            ydb ydbVar = new ydb(mebVar);
                            if (B.J.get(str2) != null) {
                                ydbVar.a(null);
                            } else {
                                new Thread(new i3a(B, str, str2, str3, arrayList, ydbVar)).start();
                            }
                            alertDialog$Builder.a.M0.run();
                            mebVar.dismiss();
                            break;
                        }
                    } else {
                        iArr[0] = 1;
                        vce vceVar = new vce();
                        String obj6 = editTextBoldCursor.getText().toString();
                        mebVar.k2 = obj6;
                        vceVar.title = obj6;
                        ConnectionsManager.getInstance(mebVar.a).sendRequest(vceVar, new hp0((Object) mebVar, (Object) editTextBoldCursor, (Object) textView, (Object) textView2, (Object) iArr, (byte) 18));
                        break;
                    }
                }
                break;
            default:
                dz0 dz0Var = (dz0) callback;
                ArrayList arrayList2 = (ArrayList) obj4;
                int[] iArr2 = (int[]) obj3;
                sd0 sd0Var = (sd0) obj2;
                cg0 cg0Var = (cg0) obj;
                h16 I = h16.I(dz0Var.c, dz0Var.K0, (FrameLayout) obj5);
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj7 = arrayList2.get(i2);
                    i2++;
                    int intValue = ((Integer) obj7).intValue();
                    k2d f = t9f.h(intValue).f();
                    if (f != null) {
                        I.d(intValue, iArr2[0] == intValue, new wcb((Object) iArr2, intValue, (Object) sd0Var, (Object) f, (Object) cg0Var, (byte) 5));
                    }
                }
                I.t = false;
                I.q0 = true;
                I.s = (short) 0;
                I.i = (byte) 3;
                I.d0(-nm.M(8.0f), -nm.M(8.0f));
                I.c0();
                break;
        }
    }

    public /* synthetic */ oh(KeyEvent.Callback callback, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = callback;
        this.e = obj;
        this.f = obj2;
        this.c = obj3;
        this.h = obj4;
        this.d = obj5;
    }
}
