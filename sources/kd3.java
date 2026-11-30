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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class kd3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final Object b;
    public final /* synthetic */ Object c;

    public kd3(h1c h1cVar) {
        this.a = (byte) 2;
        this.c = h1cVar;
        Context context = h1cVar.a.getContext();
        CharSequence charSequence = h1cVar.h;
        v8 v8Var = new v8();
        v8Var.e = TLObject.FLAG_12;
        v8Var.g = TLObject.FLAG_12;
        v8Var.l = null;
        v8Var.m = null;
        v8Var.n = false;
        v8Var.o = false;
        v8Var.p = 16;
        v8Var.i = context;
        v8Var.a = charSequence;
        this.b = v8Var;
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
                if (!gk3.E4) {
                    gk3.E4 = true;
                    SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                    String str = "Blue";
                    String string = sharedPreferences.getString("lastDayTheme", "Blue");
                    if (xrb.O0(string) == null || xrb.O0(string).o()) {
                        string = "Blue";
                    }
                    String str2 = "Dark Blue";
                    String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    if (xrb.O0(string2) == null || !xrb.O0(string2).o()) {
                        string2 = "Dark Blue";
                    }
                    wrb wrbVar = xrb.I;
                    if (!string.equals(string2)) {
                        str2 = string2;
                    } else if (wrbVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        boolean o = xrb.I.o();
                        boolean z = !o;
                        wrb O0 = o ? xrb.O0(str2) : xrb.O0(str);
                        p59 p59Var = ((md3) this.c).d;
                        p59Var.K(o ? p59Var.e[0] - 1 : 0);
                        ((md3) this.c).e.getImageView().d();
                        int[] iArr = {(((md3) this.c).e.getImageView().getMeasuredWidth() / 2) + r6, jl9.v(3.0f, ((md3) this.c).e.getImageView().getMeasuredHeight() / 2, r6)};
                        ((md3) this.c).e.getImageView().getLocationInWindow(iArr);
                        int i = iArr[0];
                        int i2 = iArr[1];
                        lq7.e().k(lq7.w4, O0, Boolean.FALSE, iArr, -1, Boolean.valueOf(z), ((md3) this.c).e.getImageView(), ((md3) this.c).e, new mv2((Object) this, this.b, (byte) 28));
                        break;
                    }
                    str = string;
                    boolean o2 = xrb.I.o();
                    boolean z2 = !o2;
                    if (o2) {
                    }
                    p59 p59Var2 = ((md3) this.c).d;
                    p59Var2.K(o2 ? p59Var2.e[0] - 1 : 0);
                    ((md3) this.c).e.getImageView().d();
                    int[] iArr2 = {(((md3) this.c).e.getImageView().getMeasuredWidth() / 2) + i, jl9.v(3.0f, ((md3) this.c).e.getImageView().getMeasuredHeight() / 2, i2)};
                    ((md3) this.c).e.getImageView().getLocationInWindow(iArr2);
                    int i3 = iArr2[0];
                    int i22 = iArr2[1];
                    lq7.e().k(lq7.w4, O0, Boolean.FALSE, iArr2, -1, Boolean.valueOf(z2), ((md3) this.c).e.getImageView(), ((md3) this.c).e, new mv2((Object) this, this.b, (byte) 28));
                }
                break;
            case 1:
                px6 px6Var = (px6) this.c;
                rx6 rx6Var = px6Var.z.r;
                oy6 oy6Var = (oy6) this.b;
                rx6Var.E = oy6Var;
                oy6Var.l();
                px6Var.w.setVisibility(4);
                px6Var.x.setVisibility(0);
                break;
            case 2:
                h1c h1cVar = (h1c) this.c;
                Window.Callback callback = h1cVar.k;
                if (callback != null && h1cVar.l) {
                    callback.onMenuItemSelected(0, (v8) this.b);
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

    public /* synthetic */ kd3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public kd3(Context context, Intent intent) {
        this.a = (byte) 3;
        this.b = context;
        this.c = intent;
    }
}
