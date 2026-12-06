// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class i46 implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ uh5 c;
    public final /* synthetic */ Long d;

    public /* synthetic */ i46(LaunchActivity launchActivity, uh5 uh5Var, Long l, byte b) {
        this.a = b;
        this.b = launchActivity;
        this.c = uh5Var;
        this.d = l;
    }

    @Override // mkc
    public final void a(Object obj) {
        byte b = this.a;
        Long l = this.d;
        uh5 uh5Var = this.c;
        LaunchActivity launchActivity = this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                try {
                    uh5Var.run();
                } catch (Exception e) {
                    if4.g(e, true);
                }
                e Q = LaunchActivity.Q();
                if (storyItem != null) {
                    if (!(storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                        if (Q != null) {
                            storyItem.dialogId = l.longValue();
                            dkb createOverlayStoryViewer = Q.createOverlayStoryViewer();
                            createOverlayStoryViewer.z();
                            createOverlayStoryViewer.J(launchActivity, storyItem, null);
                            break;
                        }
                    } else {
                        h41 Y = h41.Y();
                        if (Y != null) {
                            gu2.u(null, 2131744202, Y, R.raw.story_bomb1, 36);
                            break;
                        }
                    }
                } else {
                    h41 Y2 = h41.Y();
                    if (Y2 != null) {
                        gu2.u(null, 2131744202, Y2, R.raw.story_bomb2, 36);
                        break;
                    }
                }
                break;
            default:
                String str2 = LaunchActivity.C1;
                try {
                    uh5Var.run();
                } catch (Exception e2) {
                    if4.g(e2, true);
                }
                e Q2 = LaunchActivity.Q();
                if (storyItem != null) {
                    if (!(storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                        if (Q2 != null) {
                            storyItem.dialogId = l.longValue();
                            dkb createOverlayStoryViewer2 = Q2.createOverlayStoryViewer();
                            createOverlayStoryViewer2.z();
                            createOverlayStoryViewer2.J(launchActivity, storyItem, null);
                            break;
                        }
                    } else {
                        h41 Y3 = h41.Y();
                        if (Y3 != null) {
                            gu2.u(null, 2131744202, Y3, R.raw.story_bomb1, 36);
                            break;
                        }
                    }
                } else {
                    h41 Y4 = h41.Y();
                    if (Y4 != null) {
                        gu2.u(null, 2131744202, Y4, R.raw.story_bomb2, 36);
                        break;
                    }
                }
                break;
        }
    }
}
