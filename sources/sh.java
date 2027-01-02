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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class sh implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ KeyEvent.Callback b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ sh(Calendar calendar, gt7 gt7Var, mo0 mo0Var, no0 no0Var, gp0 gp0Var, t25 t25Var) {
        this.a = (byte) 3;
        this.c = calendar;
        this.b = gt7Var;
        this.e = mo0Var;
        this.f = no0Var;
        this.h = gp0Var;
        this.d = t25Var;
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
                gt7 gt7Var = (gt7) callback;
                sj sjVar = (sj) obj5;
                uj ujVar = (uj) obj4;
                Calendar calendar = (Calendar) obj3;
                qk qkVar = (qk) obj2;
                t25 t25Var = (t25) obj;
                boolean g = sk.g(null, null, 0L, 0L, 0, gt7Var, sjVar, ujVar);
                calendar.setTimeInMillis(System.currentTimeMillis());
                calendar.add(6, gt7Var.getValue());
                calendar.set(11, sjVar.getValue());
                calendar.set(12, ujVar.getValue());
                if (g) {
                    calendar.set(13, 0);
                    calendar.set(14, 0);
                }
                qkVar.y((int) (calendar.getTimeInMillis() / 1000), 0, true);
                ((ny0) t25Var.a).z0.run();
                break;
            case 1:
                gt7 gt7Var2 = (gt7) callback;
                ak akVar = (ak) obj5;
                bk bkVar = (bk) obj4;
                Calendar calendar2 = (Calendar) obj3;
                qo9 qo9Var = (qo9) obj2;
                t25 t25Var2 = (t25) obj;
                boolean g2 = sk.g(null, null, 0L, 0L, 0, gt7Var2, akVar, bkVar);
                calendar2.setTimeInMillis(System.currentTimeMillis());
                calendar2.add(6, gt7Var2.getValue());
                calendar2.set(11, akVar.getValue());
                calendar2.set(12, bkVar.getValue());
                if (g2) {
                    calendar2.set(13, 0);
                    calendar2.set(14, 0);
                }
                int timeInMillis = (int) (calendar2.getTimeInMillis() / 1000);
                vz9 vz9Var = (vz9) qo9Var.b;
                ((boolean[]) qo9Var.c)[0] = true;
                vz9Var.c(Integer.valueOf(timeInMillis));
                ((ny0) t25Var2.a).z0.run();
                break;
            case 2:
                gt7 gt7Var3 = (gt7) callback;
                gt7 gt7Var4 = (gt7) obj5;
                gt7 gt7Var5 = (gt7) obj4;
                Calendar calendar3 = (Calendar) obj3;
                sk.b(gt7Var3, gt7Var4, gt7Var5);
                calendar3.set(1, gt7Var5.getValue());
                calendar3.set(2, gt7Var4.getValue());
                calendar3.set(5, gt7Var3.getValue());
                calendar3.set(12, 0);
                calendar3.set(11, 0);
                calendar3.set(13, 0);
                ((ag7) obj2).a((int) (calendar3.getTimeInMillis() / 1000));
                ((ny0) ((t25) obj).a).z0.run();
                break;
            case 3:
                Calendar calendar4 = (Calendar) obj3;
                calendar4.setTimeInMillis((((gt7) callback).getValue() * 86400000) + System.currentTimeMillis());
                calendar4.set(11, ((mo0) obj5).getValue());
                calendar4.set(12, ((no0) obj4).getValue() * 5);
                ((gp0) obj2).y((int) (calendar4.getTimeInMillis() / 1000), 0, true);
                ((ny0) ((t25) obj).a).z0.run();
                break;
            case 4:
                i2b i2bVar = (i2b) callback;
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
                            if (!i2bVar.j2) {
                                pm.E3(editTextBoldCursor);
                                try {
                                    editTextBoldCursor.performHapticFeedback(3, 2);
                                } catch (Exception unused) {
                                }
                            }
                            pm.x1(editTextBoldCursor);
                            u6a B = u6a.B(i2bVar.a);
                            String str = i2bVar.k2;
                            String str2 = i2bVar.h2;
                            String str3 = i2bVar.T1;
                            ArrayList arrayList = i2bVar.R1;
                            x1b x1bVar = new x1b(i2bVar);
                            if (B.J.get(str2) != null) {
                                x1bVar.a(null);
                            } else {
                                new Thread(new ct9(B, str, str2, str3, arrayList, x1bVar)).start();
                            }
                            alertDialog$Builder.a.M0.run();
                            i2bVar.dismiss();
                            break;
                        }
                    } else {
                        iArr[0] = 1;
                        eme emeVar = new eme();
                        String obj6 = editTextBoldCursor.getText().toString();
                        i2bVar.k2 = obj6;
                        emeVar.title = obj6;
                        ConnectionsManager.getInstance(i2bVar.a).sendRequest(emeVar, new wo0((Object) i2bVar, (Object) editTextBoldCursor, (Object) textView, (Object) textView2, (Object) iArr, (byte) 19));
                        break;
                    }
                }
                break;
            default:
                ny0 ny0Var = (ny0) callback;
                ArrayList arrayList2 = (ArrayList) obj4;
                int[] iArr2 = (int[]) obj3;
                md0 md0Var = (md0) obj2;
                vf0 vf0Var = (vf0) obj;
                uv5 I = uv5.I(ny0Var.c, ny0Var.K0, (FrameLayout) obj5);
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj7 = arrayList2.get(i2);
                    i2++;
                    int intValue = ((Integer) obj7).intValue();
                    w8d f = yhf.h(intValue).f();
                    if (f != null) {
                        I.d(intValue, iArr2[0] == intValue, new v0b((Object) iArr2, intValue, (Object) md0Var, (Object) f, (Object) vf0Var, (byte) 5));
                    }
                }
                I.t = false;
                I.q0 = true;
                I.s = (short) 0;
                I.i = (byte) 3;
                I.d0(-pm.M(8.0f), -pm.M(8.0f));
                I.c0();
                break;
        }
    }

    public /* synthetic */ sh(KeyEvent.Callback callback, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = callback;
        this.e = obj;
        this.f = obj2;
        this.c = obj3;
        this.h = obj4;
        this.d = obj5;
    }
}
