// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class pda {
    public final byte a;
    public final ruc b;
    public final TL_stories.StoryReaction c;

    public pda(ruc rucVar) {
        this.a = (byte) 1;
        this.b = rucVar;
        this.c = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public pda(int i) {
        this.a = i;
        this.b = null;
        this.c = null;
    }

    public pda(TL_stories.StoryReaction storyReaction) {
        this.a = (byte) 1;
        this.b = null;
        this.c = storyReaction;
    }
}
