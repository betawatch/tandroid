// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class l36 implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ b36 c;
    public final /* synthetic */ Long d;

    public /* synthetic */ l36(LaunchActivity launchActivity, b36 b36Var, Long l, byte b) {
        this.a = b;
        this.b = launchActivity;
        this.c = b36Var;
        this.d = l;
    }

    @Override // yjf
    public final void a(Object obj) {
        byte b = this.a;
        Long l = this.d;
        b36 b36Var = this.c;
        LaunchActivity launchActivity = this.b;
        e0d e0dVar = (e0d) obj;
        switch (b) {
            case 0:
                String str = LaunchActivity.I1;
                try {
                    b36Var.run();
                } catch (Exception e) {
                    qe4.g(e, true);
                }
                e R = LaunchActivity.R();
                if (e0dVar != null) {
                    if (!(e0dVar instanceof g0d)) {
                        if (R != null) {
                            e0dVar.dialogId = l.longValue();
                            efb createOverlayStoryViewer = R.createOverlayStoryViewer();
                            createOverlayStoryViewer.z();
                            createOverlayStoryViewer.J(launchActivity, e0dVar, null);
                            break;
                        }
                    } else {
                        j41 Y = j41.Y();
                        if (Y != null) {
                            os2.v(null, 2131744020, Y, R.raw.story_bomb1, 36);
                            break;
                        }
                    }
                } else {
                    j41 Y2 = j41.Y();
                    if (Y2 != null) {
                        os2.v(null, 2131744020, Y2, R.raw.story_bomb2, 36);
                        break;
                    }
                }
                break;
            default:
                String str2 = LaunchActivity.I1;
                try {
                    b36Var.run();
                } catch (Exception e2) {
                    qe4.g(e2, true);
                }
                e R2 = LaunchActivity.R();
                if (e0dVar != null) {
                    if (!(e0dVar instanceof g0d)) {
                        if (R2 != null) {
                            e0dVar.dialogId = l.longValue();
                            efb createOverlayStoryViewer2 = R2.createOverlayStoryViewer();
                            createOverlayStoryViewer2.z();
                            createOverlayStoryViewer2.J(launchActivity, e0dVar, null);
                            break;
                        }
                    } else {
                        j41 Y3 = j41.Y();
                        if (Y3 != null) {
                            os2.v(null, 2131744020, Y3, R.raw.story_bomb1, 36);
                            break;
                        }
                    }
                } else {
                    j41 Y4 = j41.Y();
                    if (Y4 != null) {
                        os2.v(null, 2131744020, Y4, R.raw.story_bomb2, 36);
                        break;
                    }
                }
                break;
        }
    }
}
