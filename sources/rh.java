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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rh implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ KeyEvent.Callback b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ rh(Calendar calendar, c68 c68Var, rp0 rp0Var, sp0 sp0Var, nq0 nq0Var, mgf mgfVar) {
        this.a = (byte) 3;
        this.c = calendar;
        this.b = c68Var;
        this.e = rp0Var;
        this.f = sp0Var;
        this.h = nq0Var;
        this.d = mgfVar;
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
                c68 c68Var = (c68) callback;
                zj zjVar = (zj) obj5;
                bk bkVar = (bk) obj4;
                Calendar calendar = (Calendar) obj3;
                bl blVar = (bl) obj2;
                mgf mgfVar = (mgf) obj;
                boolean g = dl.g(null, null, 0L, 0L, 0, c68Var, zjVar, bkVar);
                calendar.setTimeInMillis(System.currentTimeMillis());
                calendar.add(6, c68Var.getValue());
                calendar.set(11, zjVar.getValue());
                calendar.set(12, bkVar.getValue());
                if (g) {
                    calendar.set(13, 0);
                    calendar.set(14, 0);
                }
                blVar.D((int) (calendar.getTimeInMillis() / 1000), 0, true);
                ((d01) mgfVar.b).z0.run();
                break;
            case 1:
                c68 c68Var2 = (c68) callback;
                ik ikVar = (ik) obj5;
                jk jkVar = (jk) obj4;
                Calendar calendar2 = (Calendar) obj3;
                m6a m6aVar = (m6a) obj2;
                mgf mgfVar2 = (mgf) obj;
                boolean g2 = dl.g(null, null, 0L, 0L, 0, c68Var2, ikVar, jkVar);
                calendar2.setTimeInMillis(System.currentTimeMillis());
                calendar2.add(6, c68Var2.getValue());
                calendar2.set(11, ikVar.getValue());
                calendar2.set(12, jkVar.getValue());
                if (g2) {
                    calendar2.set(13, 0);
                    calendar2.set(14, 0);
                }
                int timeInMillis = (int) (calendar2.getTimeInMillis() / 1000);
                fia fiaVar = (fia) m6aVar.b;
                ((boolean[]) m6aVar.c)[0] = true;
                fiaVar.c(Integer.valueOf(timeInMillis));
                ((d01) mgfVar2.b).z0.run();
                break;
            case 2:
                c68 c68Var3 = (c68) callback;
                c68 c68Var4 = (c68) obj5;
                c68 c68Var5 = (c68) obj4;
                Calendar calendar3 = (Calendar) obj3;
                dl.b(c68Var3, c68Var4, c68Var5);
                calendar3.set(1, c68Var5.getValue());
                calendar3.set(2, c68Var4.getValue());
                calendar3.set(5, c68Var3.getValue());
                calendar3.set(12, 0);
                calendar3.set(11, 0);
                calendar3.set(13, 0);
                ((ts7) obj2).a((int) (calendar3.getTimeInMillis() / 1000));
                ((d01) ((mgf) obj).b).z0.run();
                break;
            case 3:
                Calendar calendar4 = (Calendar) obj3;
                calendar4.setTimeInMillis((((c68) callback).getValue() * 86400000) + System.currentTimeMillis());
                calendar4.set(11, ((rp0) obj5).getValue());
                calendar4.set(12, ((sp0) obj4).getValue() * 5);
                ((nq0) obj2).D((int) (calendar4.getTimeInMillis() / 1000), 0, true);
                ((d01) ((mgf) obj).b).z0.run();
                break;
            case 4:
                bob bobVar = (bob) callback;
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
                            if (!bobVar.j2) {
                                an.E3(editTextBoldCursor);
                                try {
                                    editTextBoldCursor.performHapticFeedback(3, 2);
                                } catch (Exception unused) {
                                }
                            }
                            an.x1(editTextBoldCursor);
                            wpa B = wpa.B(bobVar.a);
                            String str = bobVar.k2;
                            String str2 = bobVar.h2;
                            String str3 = bobVar.T1;
                            ArrayList arrayList = bobVar.R1;
                            nnb nnbVar = new nnb(bobVar);
                            if (B.J.get(str2) != null) {
                                nnbVar.a(null);
                            } else {
                                new Thread(new fba(B, str, str2, str3, arrayList, nnbVar)).start();
                            }
                            alertDialog$Builder.a.M0.run();
                            bobVar.dismiss();
                            break;
                        }
                    } else {
                        iArr[0] = 1;
                        aid aidVar = new aid();
                        String obj6 = editTextBoldCursor.getText().toString();
                        bobVar.k2 = obj6;
                        aidVar.title = obj6;
                        ConnectionsManager.getInstance(bobVar.a).sendRequest(aidVar, new dq0((Object) bobVar, (Object) editTextBoldCursor, (Object) textView, (Object) textView2, (Object) iArr, (byte) 18));
                        break;
                    }
                }
                break;
            default:
                d01 d01Var = (d01) callback;
                ArrayList arrayList2 = (ArrayList) obj4;
                int[] iArr2 = (int[]) obj3;
                je0 je0Var = (je0) obj2;
                vg0 vg0Var = (vg0) obj;
                y66 I = y66.I(d01Var.c, d01Var.K0, (FrameLayout) obj5);
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj7 = arrayList2.get(i2);
                    i2++;
                    int intValue = ((Integer) obj7).intValue();
                    TLRPC.User f = mfe.h(intValue).f();
                    if (f != null) {
                        I.d(intValue, iArr2[0] == intValue, new lmb((Object) iArr2, intValue, (Object) je0Var, (Object) f, (Object) vg0Var, (byte) 5));
                    }
                }
                I.t = false;
                I.q0 = true;
                I.s = (short) 0;
                I.i = (byte) 3;
                I.d0(-an.M(8.0f), -an.M(8.0f));
                I.c0();
                break;
        }
    }

    public /* synthetic */ rh(KeyEvent.Callback callback, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = callback;
        this.e = obj;
        this.f = obj2;
        this.c = obj3;
        this.h = obj4;
        this.d = obj5;
    }
}
