// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class og2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vg2 b;

    public /* synthetic */ og2(vg2 vg2Var, byte b) {
        this.a = b;
        this.b = vg2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vg2 vg2Var = this.b;
        switch (b) {
            case 0:
                vg2Var.N.manage_stories = !r1.manage_stories;
                vg2Var.c.j3.O(true);
                vg2Var.f0(true);
                break;
            case 1:
                knb knbVar = vg2Var.N;
                knbVar.transfer_stars = true;
                knbVar.transfer_and_upgrade_gifts = true;
                knbVar.change_gift_settings = true;
                knbVar.sell_gifts = true;
                knbVar.view_gifts = true;
                vg2Var.c.j3.O(true);
                vg2Var.f0(true);
                break;
            case 2:
                knb knbVar2 = vg2Var.N;
                knbVar2.edit_username = true;
                knbVar2.edit_profile_photo = true;
                knbVar2.edit_bio = true;
                knbVar2.edit_name = true;
                vg2Var.c.j3.O(true);
                vg2Var.f0(true);
                break;
            case 3:
                vg2Var.c.j3.O(true);
                vg2Var.f0(true);
                break;
            default:
                String obj = vg2Var.f.getText().toString();
                String str = vg2Var.H;
                if (str == null || !TextUtils.equals(str, obj)) {
                    vg2Var.y = false;
                    if (!TextUtils.isEmpty(obj)) {
                        sz9 sz9Var = vg2Var.d;
                        vg2Var.H = obj;
                        int i = vg2Var.I;
                        vg2Var.I = i + 1;
                        sz9Var.h(obj, true, false, true, false, false, 0L, false, 0, i, 0L, null);
                        break;
                    } else {
                        vg2Var.H = null;
                        vg2Var.d.b();
                        vg2Var.c.j3.O(true);
                        break;
                    }
                }
                break;
        }
    }
}
