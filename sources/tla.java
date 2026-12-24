// default package

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class tla {
    public final ImageReceiver a;
    public int b;
    public StaticLayout c;
    public final TextPaint d;
    public sma e;
    public final /* synthetic */ ula f;

    public tla(ula ulaVar) {
        this.f = ulaVar;
        ImageReceiver imageReceiver = new ImageReceiver(ulaVar);
        this.a = imageReceiver;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        imageReceiver.C1 = true;
        imageReceiver.p0(cn.M(6.0f));
        textPaint.setColor(-1);
        textPaint.setTextSize(cn.M(13.0f));
    }

    public final void a(int i) {
        ula ulaVar = this.f;
        ArrayList arrayList = ulaVar.I;
        if (i < 0 || i >= arrayList.size()) {
            return;
        }
        this.e = (sma) arrayList.get(i);
        boolean z = ulaVar.w;
        ImageReceiver imageReceiver = this.a;
        if (z) {
            imageReceiver.H();
        }
        sma smaVar = this.e;
        TL_stories.StoryItem storyItem = smaVar.a;
        if (storyItem != null) {
            kqb.x(imageReceiver, storyItem);
        } else {
            tpb tpbVar = smaVar.b;
            jd5[] jd5VarArr = kqb.a;
            if (tpbVar.c.K) {
                imageReceiver.Y(xz5.g(tpbVar.f), "320_180", null, null, null, 0L, null, null, 0);
            } else {
                imageReceiver.Y(xz5.g(tpbVar.e), "320_180", null, null, null, 0L, null, null, 0);
            }
        }
        b();
    }

    public final void b() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TL_stories.StoryItem storyItem = this.e.a;
        if (storyItem != null) {
            ula.a(spannableStringBuilder, storyItem.views, false);
        }
        if (spannableStringBuilder.length() == 0) {
            this.c = null;
            return;
        }
        ula ulaVar = this.f;
        int i = (int) (ulaVar.N + 1.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        TextPaint textPaint = this.d;
        StaticLayout c = ekb.c(spannableStringBuilder, textPaint, i, alignment, 0.0f, null, ConnectionsManager.DEFAULT_DATACENTER_ID, 1, true);
        this.c = c;
        if (c.getLineCount() > 1) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("");
            ula.a(spannableStringBuilder2, this.e.a.views, true);
            this.c = ekb.c(spannableStringBuilder2, textPaint, (int) (ulaVar.N + 1.0f), alignment, 0.0f, null, ConnectionsManager.DEFAULT_DATACENTER_ID, 2, true);
        }
    }
}
