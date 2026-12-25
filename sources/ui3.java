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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ui3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final Object b;
    public final /* synthetic */ Object c;

    public ui3(zgc zgcVar) {
        this.a = (byte) 2;
        this.c = zgcVar;
        Context context = zgcVar.a.getContext();
        CharSequence charSequence = zgcVar.h;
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
                if (!eq3.I4) {
                    eq3.I4 = true;
                    SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                    String str = "Blue";
                    String string = sharedPreferences.getString("lastDayTheme", "Blue");
                    if (d7c.Q0(string) == null || d7c.Q0(string).o()) {
                        string = "Blue";
                    }
                    String str2 = "Dark Blue";
                    String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    if (d7c.Q0(string2) == null || !d7c.Q0(string2).o()) {
                        string2 = "Dark Blue";
                    }
                    c7c c7cVar = d7c.I;
                    if (!string.equals(string2)) {
                        str2 = string2;
                    } else if (c7cVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        boolean o = d7c.I.o();
                        boolean z = !o;
                        c7c Q0 = o ? d7c.Q0(str2) : d7c.Q0(str);
                        vi9 vi9Var = ((wi3) this.c).d;
                        vi9Var.L(o ? vi9Var.e[0] - 1 : 0);
                        ((wi3) this.c).e.getImageView().d();
                        int[] iArr = {(((wi3) this.c).e.getImageView().getMeasuredWidth() / 2) + r6, hd9.v(3.0f, ((wi3) this.c).e.getImageView().getMeasuredHeight() / 2, r6)};
                        ((wi3) this.c).e.getImageView().getLocationInWindow(iArr);
                        int i = iArr[0];
                        int i2 = iArr[1];
                        v28.e().k(v28.C4, Q0, Boolean.FALSE, iArr, -1, Boolean.valueOf(z), ((wi3) this.c).e.getImageView(), ((wi3) this.c).e, new yz2((Object) this, this.b, (byte) 28));
                        break;
                    }
                    str = string;
                    boolean o2 = d7c.I.o();
                    boolean z2 = !o2;
                    if (o2) {
                    }
                    vi9 vi9Var2 = ((wi3) this.c).d;
                    vi9Var2.L(o2 ? vi9Var2.e[0] - 1 : 0);
                    ((wi3) this.c).e.getImageView().d();
                    int[] iArr2 = {(((wi3) this.c).e.getImageView().getMeasuredWidth() / 2) + i, hd9.v(3.0f, ((wi3) this.c).e.getImageView().getMeasuredHeight() / 2, i2)};
                    ((wi3) this.c).e.getImageView().getLocationInWindow(iArr2);
                    int i3 = iArr2[0];
                    int i22 = iArr2[1];
                    v28.e().k(v28.C4, Q0, Boolean.FALSE, iArr2, -1, Boolean.valueOf(z2), ((wi3) this.c).e.getImageView(), ((wi3) this.c).e, new yz2((Object) this, this.b, (byte) 28));
                }
                break;
            case 1:
                e87 e87Var = (e87) this.c;
                g87 g87Var = e87Var.z.r;
                e97 e97Var = (e97) this.b;
                g87Var.H = e97Var;
                e97Var.l();
                e87Var.w.setVisibility(4);
                e87Var.x.setVisibility(0);
                break;
            case 2:
                zgc zgcVar = (zgc) this.c;
                Window.Callback callback = zgcVar.k;
                if (callback != null && zgcVar.l) {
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

    public /* synthetic */ ui3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public ui3(Context context, Intent intent) {
        this.a = (byte) 3;
        this.b = context;
        this.c = intent;
    }
}
