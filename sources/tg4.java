// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class tg4 extends ej0 {
    public final ArrayList d;
    public final Bitmap e;
    public final boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:6:0x01dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public tg4(int i, bqd bqdVar, Context context) {
        super(context, bqdVar);
        SparseIntArray sparseIntArray;
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.f = i;
        ArrayList arrayList2 = new ArrayList();
        wp7 w1 = wp7.w1(aee.w0);
        if (i == 0) {
            arrayList2.add(new rg4(R.drawable.msg_stories_order, 20, oo6.M0(2131746505, null), oo6.M0(2131746504, null)));
            arrayList2.add(new rg4(R.drawable.msg_stories_stealth, 15, oo6.M0(2131746499, null), oo6.M0(2131746498, null)));
            arrayList2.add(new rg4(R.drawable.menu_quality_hd, 25, oo6.M0(2131746503, null), oo6.M0(2131746502, null)));
            arrayList2.add(new rg4(R.drawable.msg_stories_views, 16, oo6.M0(2131746497, null), oo6.M0(2131746496, null)));
            arrayList2.add(new rg4(R.drawable.msg_stories_timer, 17, oo6.M0(2131746509, null), oo6.M0(2131746508, null)));
            arrayList2.add(new rg4(R.drawable.msg_stories_save, 18, oo6.M0(2131746501, null), oo6.M0(2131746500, null)));
            arrayList2.add(new rg4(R.drawable.msg_stories_caption, 21, oo6.M0(2131746511, null), oo6.M0(2131746510, null)));
            arrayList2.add(new rg4(R.drawable.msg_stories_link, 19, oo6.M0(2131746507, null), oo6.M0(2131746506, null)));
        } else if (i == 1) {
            sparseIntArray = w1.K0;
            arrayList2.add(new rg4(R.drawable.menu_premium_location, 29, oo6.M0(2131746619, null), oo6.M0(2131746618, null)));
            arrayList2.add(new rg4(R.drawable.menu_premium_clock, 30, oo6.M0(2131746617, null), oo6.M0(2131746616, null)));
            arrayList2.add(new rg4(R.drawable.menu_quickreply, 31, oo6.M0(2131746615, null), oo6.M0(2131746614, null)));
            arrayList2.add(new rg4(R.drawable.menu_feature_status, 32, oo6.M0(2131746623, null), oo6.M0(2131746622, null)));
            arrayList2.add(new rg4(R.drawable.menu_premium_away, 33, oo6.M0(2131746630, null), oo6.M0(2131746629, null)));
            arrayList2.add(new rg4(R.drawable.menu_premium_chatbot, 34, oo6.M0(2131746625, null), oo6.M0(2131746624, null)));
            arrayList2.add(new rg4(R.drawable.menu_feature_intro, 36, oo6.M0(2131746621, null), oo6.M0(2131746620, null)));
            arrayList2.add(new rg4(R.drawable.menu_premium_chatlink, 37, oo6.M0(2131746628, null), oo6.M0(2131746627, null)));
            if (sparseIntArray != null) {
                Collections.sort(arrayList2, new b21(sparseIntArray, (byte) 5));
            }
            arrayList.add(new rg4(0));
            arrayList.addAll(arrayList2);
            arrayList.add(new rg4(2));
            Bitmap createBitmap = Bitmap.createBitmap(arrayList.size(), 1, Bitmap.Config.ARGB_8888);
            this.e = createBitmap;
            Canvas canvas = new Canvas(createBitmap);
            Paint paint = new Paint();
            paint.setShader(new LinearGradient(0.0f, 0.0f, createBitmap.getWidth(), 0.0f, new int[]{fqd.v0(null, fqd.uk, false), fqd.v0(null, fqd.vk, false), fqd.v0(null, fqd.wk, false), fqd.v0(null, fqd.xk, false)}, (float[]) null, Shader.TileMode.CLAMP));
            canvas.drawRect(0.0f, 0.0f, createBitmap.getWidth(), createBitmap.getHeight(), paint);
        }
        sparseIntArray = null;
        if (sparseIntArray != null) {
        }
        arrayList.add(new rg4(0));
        arrayList.addAll(arrayList2);
        arrayList.add(new rg4(2));
        Bitmap createBitmap2 = Bitmap.createBitmap(arrayList.size(), 1, Bitmap.Config.ARGB_8888);
        this.e = createBitmap2;
        Canvas canvas2 = new Canvas(createBitmap2);
        Paint paint2 = new Paint();
        paint2.setShader(new LinearGradient(0.0f, 0.0f, createBitmap2.getWidth(), 0.0f, new int[]{fqd.v0(null, fqd.uk, false), fqd.v0(null, fqd.vk, false), fqd.v0(null, fqd.wk, false), fqd.v0(null, fqd.xk, false)}, (float[]) null, Shader.TileMode.CLAMP));
        canvas2.drawRect(0.0f, 0.0f, createBitmap2.getWidth(), createBitmap2.getHeight(), paint2);
    }
}
