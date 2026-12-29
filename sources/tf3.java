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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class tf3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final Object b;
    public final /* synthetic */ Object c;

    public tf3(nve nveVar) {
        this.a = (byte) 2;
        this.c = nveVar;
        Context context = nveVar.a.getContext();
        CharSequence charSequence = nveVar.h;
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
                if (!an3.I4) {
                    an3.I4 = true;
                    SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                    String str = "Blue";
                    String string = sharedPreferences.getString("lastDayTheme", "Blue");
                    if (yle.Q0(string) == null || yle.Q0(string).o()) {
                        string = "Blue";
                    }
                    String str2 = "Dark Blue";
                    String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    if (yle.Q0(string2) == null || !yle.Q0(string2).o()) {
                        string2 = "Dark Blue";
                    }
                    xle xleVar = yle.I;
                    if (!string.equals(string2)) {
                        str2 = string2;
                    } else if (xleVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        boolean o = yle.I.o();
                        boolean z = !o;
                        xle Q0 = o ? yle.Q0(str2) : yle.Q0(str);
                        ic9 ic9Var = ((vf3) this.c).d;
                        ic9Var.L(o ? ic9Var.e[0] - 1 : 0);
                        ((vf3) this.c).e.getImageView().d();
                        int[] iArr = {(((vf3) this.c).e.getImageView().getMeasuredWidth() / 2) + r6, y69.v(3.0f, ((vf3) this.c).e.getImageView().getMeasuredHeight() / 2, r6)};
                        ((vf3) this.c).e.getImageView().getLocationInWindow(iArr);
                        int i = iArr[0];
                        int i2 = iArr[1];
                        ex7.e().k(ex7.C4, Q0, Boolean.FALSE, iArr, -1, Boolean.valueOf(z), ((vf3) this.c).e.getImageView(), ((vf3) this.c).e, new zw2((Object) this, this.b, (byte) 28));
                        break;
                    }
                    str = string;
                    boolean o2 = yle.I.o();
                    boolean z2 = !o2;
                    if (o2) {
                    }
                    ic9 ic9Var2 = ((vf3) this.c).d;
                    ic9Var2.L(o2 ? ic9Var2.e[0] - 1 : 0);
                    ((vf3) this.c).e.getImageView().d();
                    int[] iArr2 = {(((vf3) this.c).e.getImageView().getMeasuredWidth() / 2) + i, y69.v(3.0f, ((vf3) this.c).e.getImageView().getMeasuredHeight() / 2, i2)};
                    ((vf3) this.c).e.getImageView().getLocationInWindow(iArr2);
                    int i3 = iArr2[0];
                    int i22 = iArr2[1];
                    ex7.e().k(ex7.C4, Q0, Boolean.FALSE, iArr2, -1, Boolean.valueOf(z2), ((vf3) this.c).e.getImageView(), ((vf3) this.c).e, new zw2((Object) this, this.b, (byte) 28));
                }
                break;
            case 1:
                v27 v27Var = (v27) this.c;
                x27 x27Var = v27Var.z.r;
                v37 v37Var = (v37) this.b;
                x27Var.H = v37Var;
                v37Var.l();
                v27Var.w.setVisibility(4);
                v27Var.x.setVisibility(0);
                break;
            case 2:
                nve nveVar = (nve) this.c;
                Window.Callback callback = nveVar.k;
                if (callback != null && nveVar.l) {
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
