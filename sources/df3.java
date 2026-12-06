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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class df3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final Object b;
    public final /* synthetic */ Object c;

    public df3(e5c e5cVar) {
        this.a = (byte) 2;
        this.c = e5cVar;
        Context context = e5cVar.a.getContext();
        CharSequence charSequence = e5cVar.h;
        x8 x8Var = new x8();
        x8Var.e = TLObject.FLAG_12;
        x8Var.g = TLObject.FLAG_12;
        x8Var.l = null;
        x8Var.m = null;
        x8Var.n = false;
        x8Var.o = false;
        x8Var.p = 16;
        x8Var.i = context;
        x8Var.a = charSequence;
        this.b = x8Var;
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
                if (!xl3.F4) {
                    xl3.F4 = true;
                    SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                    String str = "Blue";
                    String string = sharedPreferences.getString("lastDayTheme", "Blue");
                    if (svb.P0(string) == null || svb.P0(string).o()) {
                        string = "Blue";
                    }
                    String str2 = "Dark Blue";
                    String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    if (svb.P0(string2) == null || !svb.P0(string2).o()) {
                        string2 = "Dark Blue";
                    }
                    rvb rvbVar = svb.I;
                    if (!string.equals(string2)) {
                        str2 = string2;
                    } else if (rvbVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        boolean o = svb.I.o();
                        boolean z = !o;
                        rvb P0 = o ? svb.P0(str2) : svb.P0(str);
                        d99 d99Var = ((ff3) this.c).d;
                        d99Var.L(o ? d99Var.e[0] - 1 : 0);
                        ((ff3) this.c).e.getImageView().d();
                        int[] iArr = {(((ff3) this.c).e.getImageView().getMeasuredWidth() / 2) + r6, to9.w(3.0f, ((ff3) this.c).e.getImageView().getMeasuredHeight() / 2, r6)};
                        ((ff3) this.c).e.getImageView().getLocationInWindow(iArr);
                        int i = iArr[0];
                        int i2 = iArr[1];
                        yt7.e().k(yt7.y4, P0, Boolean.FALSE, iArr, -1, Boolean.valueOf(z), ((ff3) this.c).e.getImageView(), ((ff3) this.c).e, new dx2((Object) this, this.b, (byte) 27));
                        break;
                    }
                    str = string;
                    boolean o2 = svb.I.o();
                    boolean z2 = !o2;
                    if (o2) {
                    }
                    d99 d99Var2 = ((ff3) this.c).d;
                    d99Var2.L(o2 ? d99Var2.e[0] - 1 : 0);
                    ((ff3) this.c).e.getImageView().d();
                    int[] iArr2 = {(((ff3) this.c).e.getImageView().getMeasuredWidth() / 2) + i, to9.w(3.0f, ((ff3) this.c).e.getImageView().getMeasuredHeight() / 2, i2)};
                    ((ff3) this.c).e.getImageView().getLocationInWindow(iArr2);
                    int i3 = iArr2[0];
                    int i22 = iArr2[1];
                    yt7.e().k(yt7.y4, P0, Boolean.FALSE, iArr2, -1, Boolean.valueOf(z2), ((ff3) this.c).e.getImageView(), ((ff3) this.c).e, new dx2((Object) this, this.b, (byte) 27));
                }
                break;
            case 1:
                xz6 xz6Var = (xz6) this.c;
                zz6 zz6Var = xz6Var.z.r;
                x07 x07Var = (x07) this.b;
                zz6Var.E = x07Var;
                x07Var.l();
                xz6Var.w.setVisibility(4);
                xz6Var.x.setVisibility(0);
                break;
            case 2:
                e5c e5cVar = (e5c) this.c;
                Window.Callback callback = e5cVar.k;
                if (callback != null && e5cVar.l) {
                    callback.onMenuItemSelected(0, (x8) this.b);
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

    public /* synthetic */ df3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public df3(Context context, Intent intent) {
        this.a = (byte) 3;
        this.b = context;
        this.c = intent;
    }
}
