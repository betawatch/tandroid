// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class h16 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ y06 c;
    public final /* synthetic */ Long d;

    public /* synthetic */ h16(LaunchActivity launchActivity, y06 y06Var, Long l, byte b) {
        this.a = b;
        this.b = launchActivity;
        this.c = y06Var;
        this.d = l;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        Long l = this.d;
        y06 y06Var = this.c;
        LaunchActivity launchActivity = this.b;
        i0d i0dVar = (i0d) obj;
        switch (b) {
            case 0:
                String str = LaunchActivity.I1;
                try {
                    y06Var.run();
                } catch (Exception e) {
                    xc4.g(e, true);
                }
                e R = LaunchActivity.R();
                if (i0dVar != null) {
                    if (!(i0dVar instanceof l0d)) {
                        if (R != null) {
                            i0dVar.dialogId = l.longValue();
                            v9b createOverlayStoryViewer = R.createOverlayStoryViewer();
                            createOverlayStoryViewer.z();
                            createOverlayStoryViewer.J(launchActivity, i0dVar, null);
                            break;
                        }
                    } else {
                        d41 Y = d41.Y();
                        if (Y != null) {
                            sr2.u(null, 2131743985, Y, R.raw.story_bomb1, 36);
                            break;
                        }
                    }
                } else {
                    d41 Y2 = d41.Y();
                    if (Y2 != null) {
                        sr2.u(null, 2131743985, Y2, R.raw.story_bomb2, 36);
                        break;
                    }
                }
                break;
            default:
                String str2 = LaunchActivity.I1;
                try {
                    y06Var.run();
                } catch (Exception e2) {
                    xc4.g(e2, true);
                }
                e R2 = LaunchActivity.R();
                if (i0dVar != null) {
                    if (!(i0dVar instanceof l0d)) {
                        if (R2 != null) {
                            i0dVar.dialogId = l.longValue();
                            v9b createOverlayStoryViewer2 = R2.createOverlayStoryViewer();
                            createOverlayStoryViewer2.z();
                            createOverlayStoryViewer2.J(launchActivity, i0dVar, null);
                            break;
                        }
                    } else {
                        d41 Y3 = d41.Y();
                        if (Y3 != null) {
                            sr2.u(null, 2131743985, Y3, R.raw.story_bomb1, 36);
                            break;
                        }
                    }
                } else {
                    d41 Y4 = d41.Y();
                    if (Y4 != null) {
                        sr2.u(null, 2131743985, Y4, R.raw.story_bomb2, 36);
                        break;
                    }
                }
                break;
        }
    }
}
