// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class u66 implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ m66 c;
    public final /* synthetic */ Long d;

    public /* synthetic */ u66(LaunchActivity launchActivity, m66 m66Var, Long l, byte b) {
        this.a = b;
        this.b = launchActivity;
        this.c = m66Var;
        this.d = l;
    }

    @Override // ubf
    public final void a(Object obj) {
        byte b = this.a;
        Long l = this.d;
        m66 m66Var = this.c;
        LaunchActivity launchActivity = this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
        switch (b) {
            case 0:
                String str = LaunchActivity.I1;
                try {
                    m66Var.run();
                } catch (Exception e) {
                    ug4.g(e, true);
                }
                e R = LaunchActivity.R();
                if (storyItem != null) {
                    if (!(storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                        if (R != null) {
                            storyItem.dialogId = l.longValue();
                            lmb createOverlayStoryViewer = R.createOverlayStoryViewer();
                            createOverlayStoryViewer.z();
                            createOverlayStoryViewer.J(launchActivity, storyItem, null);
                            break;
                        }
                    } else {
                        v41 Y = v41.Y();
                        if (Y != null) {
                            eu2.v(null, 2131744022, Y, R.raw.story_bomb1, 36);
                            break;
                        }
                    }
                } else {
                    v41 Y2 = v41.Y();
                    if (Y2 != null) {
                        eu2.v(null, 2131744022, Y2, R.raw.story_bomb2, 36);
                        break;
                    }
                }
                break;
            default:
                String str2 = LaunchActivity.I1;
                try {
                    m66Var.run();
                } catch (Exception e2) {
                    ug4.g(e2, true);
                }
                e R2 = LaunchActivity.R();
                if (storyItem != null) {
                    if (!(storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                        if (R2 != null) {
                            storyItem.dialogId = l.longValue();
                            lmb createOverlayStoryViewer2 = R2.createOverlayStoryViewer();
                            createOverlayStoryViewer2.z();
                            createOverlayStoryViewer2.J(launchActivity, storyItem, null);
                            break;
                        }
                    } else {
                        v41 Y3 = v41.Y();
                        if (Y3 != null) {
                            eu2.v(null, 2131744022, Y3, R.raw.story_bomb1, 36);
                            break;
                        }
                    }
                } else {
                    v41 Y4 = v41.Y();
                    if (Y4 != null) {
                        eu2.v(null, 2131744022, Y4, R.raw.story_bomb2, 36);
                        break;
                    }
                }
                break;
        }
    }
}
