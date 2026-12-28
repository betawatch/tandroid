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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class sf3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final Object b;
    public final /* synthetic */ Object c;

    public sf3(mse mseVar) {
        this.a = (byte) 2;
        this.c = mseVar;
        Context context = mseVar.a.getContext();
        CharSequence charSequence = mseVar.h;
        w8 w8Var = new w8();
        w8Var.e = TLObject.FLAG_12;
        w8Var.g = TLObject.FLAG_12;
        w8Var.l = null;
        w8Var.m = null;
        w8Var.n = false;
        w8Var.o = false;
        w8Var.p = 16;
        w8Var.i = context;
        w8Var.a = charSequence;
        this.b = w8Var;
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
                if (!zm3.I4) {
                    zm3.I4 = true;
                    SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                    String str = "Blue";
                    String string = sharedPreferences.getString("lastDayTheme", "Blue");
                    if (aje.Q0(string) == null || aje.Q0(string).o()) {
                        string = "Blue";
                    }
                    String str2 = "Dark Blue";
                    String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    if (aje.Q0(string2) == null || !aje.Q0(string2).o()) {
                        string2 = "Dark Blue";
                    }
                    zie zieVar = aje.I;
                    if (!string.equals(string2)) {
                        str2 = string2;
                    } else if (zieVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        boolean o = aje.I.o();
                        boolean z = !o;
                        zie Q0 = o ? aje.Q0(str2) : aje.Q0(str);
                        pa9 pa9Var = ((uf3) this.c).d;
                        pa9Var.L(o ? pa9Var.e[0] - 1 : 0);
                        ((uf3) this.c).e.getImageView().d();
                        int[] iArr = {(((uf3) this.c).e.getImageView().getMeasuredWidth() / 2) + r6, g59.v(3.0f, ((uf3) this.c).e.getImageView().getMeasuredHeight() / 2, r6)};
                        ((uf3) this.c).e.getImageView().getLocationInWindow(iArr);
                        int i = iArr[0];
                        int i2 = iArr[1];
                        yv7.e().k(yv7.C4, Q0, Boolean.FALSE, iArr, -1, Boolean.valueOf(z), ((uf3) this.c).e.getImageView(), ((uf3) this.c).e, new yw2((Object) this, this.b, (byte) 28));
                        break;
                    }
                    str = string;
                    boolean o2 = aje.I.o();
                    boolean z2 = !o2;
                    if (o2) {
                    }
                    pa9 pa9Var2 = ((uf3) this.c).d;
                    pa9Var2.L(o2 ? pa9Var2.e[0] - 1 : 0);
                    ((uf3) this.c).e.getImageView().d();
                    int[] iArr2 = {(((uf3) this.c).e.getImageView().getMeasuredWidth() / 2) + i, g59.v(3.0f, ((uf3) this.c).e.getImageView().getMeasuredHeight() / 2, i2)};
                    ((uf3) this.c).e.getImageView().getLocationInWindow(iArr2);
                    int i3 = iArr2[0];
                    int i22 = iArr2[1];
                    yv7.e().k(yv7.C4, Q0, Boolean.FALSE, iArr2, -1, Boolean.valueOf(z2), ((uf3) this.c).e.getImageView(), ((uf3) this.c).e, new yw2((Object) this, this.b, (byte) 28));
                }
                break;
            case 1:
                o17 o17Var = (o17) this.c;
                q17 q17Var = o17Var.z.r;
                o27 o27Var = (o27) this.b;
                q17Var.H = o27Var;
                o27Var.l();
                o17Var.w.setVisibility(4);
                o17Var.x.setVisibility(0);
                break;
            case 2:
                mse mseVar = (mse) this.c;
                Window.Callback callback = mseVar.k;
                if (callback != null && mseVar.l) {
                    callback.onMenuItemSelected(0, (w8) this.b);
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

    public /* synthetic */ sf3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public sf3(Context context, Intent intent) {
        this.a = (byte) 3;
        this.b = context;
        this.c = intent;
    }
}
