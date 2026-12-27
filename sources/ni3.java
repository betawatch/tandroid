// default package

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.util.Log;
import android.view.View;
import android.view.Window;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ni3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final Object b;
    public final /* synthetic */ Object c;

    public ni3(m1e m1eVar) {
        this.a = (byte) 2;
        this.c = m1eVar;
        Context context = m1eVar.a.getContext();
        CharSequence charSequence = m1eVar.h;
        y8 y8Var = new y8();
        y8Var.e = TLObject.FLAG_12;
        y8Var.g = TLObject.FLAG_12;
        y8Var.l = null;
        y8Var.m = null;
        y8Var.n = false;
        y8Var.o = false;
        y8Var.p = 16;
        y8Var.i = context;
        y8Var.a = charSequence;
        this.b = y8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00be  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                if (!zp3.I4) {
                    zp3.I4 = true;
                    SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                    String str = "Blue";
                    String string = sharedPreferences.getString("lastDayTheme", "Blue");
                    if (ord.Q0(string) == null || ord.Q0(string).o()) {
                        string = "Blue";
                    }
                    String str2 = "Dark Blue";
                    String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    if (ord.Q0(string2) == null || !ord.Q0(string2).o()) {
                        string2 = "Dark Blue";
                    }
                    nrd nrdVar = ord.I;
                    if (!string.equals(string2)) {
                        str2 = string2;
                    } else if (nrdVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        boolean o = ord.I.o();
                        boolean z = !o;
                        nrd Q0 = o ? ord.Q0(str2) : ord.Q0(str);
                        qj9 qj9Var = ((pi3) this.c).d;
                        qj9Var.L(o ? qj9Var.e[0] - 1 : 0);
                        ((pi3) this.c).e.getImageView().d();
                        int[] iArr = {(((pi3) this.c).e.getImageView().getMeasuredWidth() / 2) + r6, de9.v(3.0f, ((pi3) this.c).e.getImageView().getMeasuredHeight() / 2, r6)};
                        ((pi3) this.c).e.getImageView().getLocationInWindow(iArr);
                        int i = iArr[0];
                        int i2 = iArr[1];
                        e38.e().k(e38.C4, Q0, Boolean.FALSE, iArr, -1, Boolean.valueOf(z), ((pi3) this.c).e.getImageView(), ((pi3) this.c).e, new sz2((Object) this, this.b, (byte) 28));
                        break;
                    }
                    str = string;
                    boolean o2 = ord.I.o();
                    boolean z2 = !o2;
                    if (o2) {
                    }
                    qj9 qj9Var2 = ((pi3) this.c).d;
                    qj9Var2.L(o2 ? qj9Var2.e[0] - 1 : 0);
                    ((pi3) this.c).e.getImageView().d();
                    int[] iArr2 = {(((pi3) this.c).e.getImageView().getMeasuredWidth() / 2) + i, de9.v(3.0f, ((pi3) this.c).e.getImageView().getMeasuredHeight() / 2, i2)};
                    ((pi3) this.c).e.getImageView().getLocationInWindow(iArr2);
                    int i3 = iArr2[0];
                    int i22 = iArr2[1];
                    e38.e().k(e38.C4, Q0, Boolean.FALSE, iArr2, -1, Boolean.valueOf(z2), ((pi3) this.c).e.getImageView(), ((pi3) this.c).e, new sz2((Object) this, this.b, (byte) 28));
                }
                break;
            case 1:
                m87 m87Var = (m87) this.c;
                o87 o87Var = m87Var.z.r;
                l97 l97Var = (l97) this.b;
                o87Var.H = l97Var;
                l97Var.l();
                m87Var.w.setVisibility(4);
                m87Var.x.setVisibility(0);
                break;
            case 2:
                m1e m1eVar = (m1e) this.c;
                Window.Callback callback = m1eVar.k;
                if (callback != null && m1eVar.l) {
                    callback.onMenuItemSelected(0, (y8) this.b);
                    break;
                }
                break;
            default:
                try {
                    ((Context) this.b).startActivity((Intent) this.c);
                    break;
                } catch (ActivityNotFoundException e) {
                    Log.e("DeferredLifecycleHelper", "Failed to start resolution intent", e);
                    return;
                }
        }
    }

    public /* synthetic */ ni3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public ni3(Context context, Intent intent) {
        this.a = (byte) 3;
        this.b = context;
        this.c = intent;
    }
}
