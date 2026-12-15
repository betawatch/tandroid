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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class tf3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final Object b;
    public final /* synthetic */ Object c;

    public tf3(w7c w7cVar) {
        this.a = (byte) 2;
        this.c = w7cVar;
        Context context = w7cVar.a.getContext();
        CharSequence charSequence = w7cVar.h;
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
                if (!om3.F4) {
                    om3.F4 = true;
                    SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                    String str = "Blue";
                    String string = sharedPreferences.getString("lastDayTheme", "Blue");
                    if (gyb.O0(string) == null || gyb.O0(string).o()) {
                        string = "Blue";
                    }
                    String str2 = "Dark Blue";
                    String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    if (gyb.O0(string2) == null || !gyb.O0(string2).o()) {
                        string2 = "Dark Blue";
                    }
                    fyb fybVar = gyb.I;
                    if (!string.equals(string2)) {
                        str2 = string2;
                    } else if (fybVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        boolean o = gyb.I.o();
                        boolean z = !o;
                        fyb O0 = o ? gyb.O0(str2) : gyb.O0(str);
                        gb9 gb9Var = ((vf3) this.c).d;
                        gb9Var.L(o ? gb9Var.e[0] - 1 : 0);
                        ((vf3) this.c).e.getImageView().d();
                        int[] iArr = {(((vf3) this.c).e.getImageView().getMeasuredWidth() / 2) + r6, ss9.v(3.0f, ((vf3) this.c).e.getImageView().getMeasuredHeight() / 2, r6)};
                        ((vf3) this.c).e.getImageView().getLocationInWindow(iArr);
                        int i = iArr[0];
                        int i2 = iArr[1];
                        uv7.e().k(uv7.y4, O0, Boolean.FALSE, iArr, -1, Boolean.valueOf(z), ((vf3) this.c).e.getImageView(), ((vf3) this.c).e, new ty2((Object) this, this.b, (byte) 26));
                        break;
                    }
                    str = string;
                    boolean o2 = gyb.I.o();
                    boolean z2 = !o2;
                    if (o2) {
                    }
                    gb9 gb9Var2 = ((vf3) this.c).d;
                    gb9Var2.L(o2 ? gb9Var2.e[0] - 1 : 0);
                    ((vf3) this.c).e.getImageView().d();
                    int[] iArr2 = {(((vf3) this.c).e.getImageView().getMeasuredWidth() / 2) + i, ss9.v(3.0f, ((vf3) this.c).e.getImageView().getMeasuredHeight() / 2, i2)};
                    ((vf3) this.c).e.getImageView().getLocationInWindow(iArr2);
                    int i3 = iArr2[0];
                    int i22 = iArr2[1];
                    uv7.e().k(uv7.y4, O0, Boolean.FALSE, iArr2, -1, Boolean.valueOf(z2), ((vf3) this.c).e.getImageView(), ((vf3) this.c).e, new ty2((Object) this, this.b, (byte) 26));
                }
                break;
            case 1:
                q17 q17Var = (q17) this.c;
                s17 s17Var = q17Var.z.r;
                p27 p27Var = (p27) this.b;
                s17Var.E = p27Var;
                p27Var.l();
                q17Var.w.setVisibility(4);
                q17Var.x.setVisibility(0);
                break;
            case 2:
                w7c w7cVar = (w7c) this.c;
                Window.Callback callback = w7cVar.k;
                if (callback != null && w7cVar.l) {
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

    public /* synthetic */ tf3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public tf3(Context context, Intent intent) {
        this.a = (byte) 3;
        this.b = context;
        this.c = intent;
    }
}
