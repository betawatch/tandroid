// default package

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class lka {
    public final ImageReceiver a;
    public int b;
    public StaticLayout c;
    public final TextPaint d;
    public kla e;
    public final /* synthetic */ mka f;

    public lka(mka mkaVar) {
        this.f = mkaVar;
        ImageReceiver imageReceiver = new ImageReceiver(mkaVar);
        this.a = imageReceiver;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        imageReceiver.C1 = true;
        imageReceiver.p0(an.M(6.0f));
        textPaint.setColor(-1);
        textPaint.setTextSize(an.M(13.0f));
    }

    public final void a(int i) {
        mka mkaVar = this.f;
        ArrayList arrayList = mkaVar.I;
        if (i < 0 || i >= arrayList.size()) {
            return;
        }
        this.e = (kla) arrayList.get(i);
        boolean z = mkaVar.w;
        ImageReceiver imageReceiver = this.a;
        if (z) {
            imageReceiver.H();
        }
        kla klaVar = this.e;
        TL_stories.StoryItem storyItem = klaVar.a;
        if (storyItem != null) {
            epb.x(imageReceiver, storyItem);
        } else {
            mob mobVar = klaVar.b;
            cd5[] cd5VarArr = epb.a;
            if (mobVar.c.K) {
                imageReceiver.Y(mz5.g(mobVar.f), "320_180", null, null, null, 0L, null, null, 0);
            } else {
                imageReceiver.Y(mz5.g(mobVar.e), "320_180", null, null, null, 0L, null, null, 0);
            }
        }
        b();
    }

    public final void b() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TL_stories.StoryItem storyItem = this.e.a;
        if (storyItem != null) {
            mka.a(spannableStringBuilder, storyItem.views, false);
        }
        if (spannableStringBuilder.length() == 0) {
            this.c = null;
            return;
        }
        mka mkaVar = this.f;
        int i = (int) (mkaVar.N + 1.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        TextPaint textPaint = this.d;
        StaticLayout c = yib.c(spannableStringBuilder, textPaint, i, alignment, 0.0f, null, ConnectionsManager.DEFAULT_DATACENTER_ID, 1, true);
        this.c = c;
        if (c.getLineCount() > 1) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("");
            mka.a(spannableStringBuilder2, this.e.a.views, true);
            this.c = yib.c(spannableStringBuilder2, textPaint, (int) (mkaVar.N + 1.0f), alignment, 0.0f, null, ConnectionsManager.DEFAULT_DATACENTER_ID, 2, true);
        }
    }
}
