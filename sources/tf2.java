// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class tf2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ag2 b;

    public /* synthetic */ tf2(ag2 ag2Var, byte b) {
        this.a = b;
        this.b = ag2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ag2 ag2Var = this.b;
        switch (b) {
            case 0:
                ag2Var.N.manage_stories = !r1.manage_stories;
                ag2Var.c.j3.O(true);
                ag2Var.g0(true);
                break;
            case 1:
                bib bibVar = ag2Var.N;
                bibVar.transfer_stars = true;
                bibVar.transfer_and_upgrade_gifts = true;
                bibVar.change_gift_settings = true;
                bibVar.sell_gifts = true;
                bibVar.view_gifts = true;
                ag2Var.c.j3.O(true);
                ag2Var.g0(true);
                break;
            case 2:
                bib bibVar2 = ag2Var.N;
                bibVar2.edit_username = true;
                bibVar2.edit_profile_photo = true;
                bibVar2.edit_bio = true;
                bibVar2.edit_name = true;
                ag2Var.c.j3.O(true);
                ag2Var.g0(true);
                break;
            case 3:
                ag2Var.c.j3.O(true);
                ag2Var.g0(true);
                break;
            default:
                String obj = ag2Var.f.getText().toString();
                String str = ag2Var.H;
                if (str == null || !TextUtils.equals(str, obj)) {
                    ag2Var.y = false;
                    if (!TextUtils.isEmpty(obj)) {
                        jv9 jv9Var = ag2Var.d;
                        ag2Var.H = obj;
                        int i = ag2Var.I;
                        ag2Var.I = i + 1;
                        jv9Var.h(obj, true, false, true, false, false, 0L, false, 0, i, 0L, null);
                        break;
                    } else {
                        ag2Var.H = null;
                        ag2Var.d.b();
                        ag2Var.c.j3.O(true);
                        break;
                    }
                }
                break;
        }
    }
}
