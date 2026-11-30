// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b26 implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ qi5 c;
    public final /* synthetic */ Long d;

    public /* synthetic */ b26(LaunchActivity launchActivity, qi5 qi5Var, Long l, byte b) {
        this.a = b;
        this.b = launchActivity;
        this.c = qi5Var;
        this.d = l;
    }

    @Override // ngc
    public final void a(Object obj) {
        byte b = this.a;
        Long l = this.d;
        qi5 qi5Var = this.c;
        LaunchActivity launchActivity = this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                try {
                    qi5Var.run();
                } catch (Exception e) {
                    ed4.g(e, true);
                }
                e Q = LaunchActivity.Q();
                if (storyItem != null) {
                    if (!(storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                        if (Q != null) {
                            storyItem.dialogId = l.longValue();
                            jgb createOverlayStoryViewer = Q.createOverlayStoryViewer();
                            createOverlayStoryViewer.z();
                            createOverlayStoryViewer.J(launchActivity, storyItem, null);
                            break;
                        }
                    } else {
                        e31 Y = e31.Y();
                        if (Y != null) {
                            ls2.u(null, 2131744252, Y, R.raw.story_bomb1, 36);
                            break;
                        }
                    }
                } else {
                    e31 Y2 = e31.Y();
                    if (Y2 != null) {
                        ls2.u(null, 2131744252, Y2, R.raw.story_bomb2, 36);
                        break;
                    }
                }
                break;
            default:
                String str2 = LaunchActivity.C1;
                try {
                    qi5Var.run();
                } catch (Exception e2) {
                    ed4.g(e2, true);
                }
                e Q2 = LaunchActivity.Q();
                if (storyItem != null) {
                    if (!(storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                        if (Q2 != null) {
                            storyItem.dialogId = l.longValue();
                            jgb createOverlayStoryViewer2 = Q2.createOverlayStoryViewer();
                            createOverlayStoryViewer2.z();
                            createOverlayStoryViewer2.J(launchActivity, storyItem, null);
                            break;
                        }
                    } else {
                        e31 Y3 = e31.Y();
                        if (Y3 != null) {
                            ls2.u(null, 2131744252, Y3, R.raw.story_bomb1, 36);
                            break;
                        }
                    }
                } else {
                    e31 Y4 = e31.Y();
                    if (Y4 != null) {
                        ls2.u(null, 2131744252, Y4, R.raw.story_bomb2, 36);
                        break;
                    }
                }
                break;
        }
    }
}
