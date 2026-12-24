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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class hc4 extends vh0 {
    public final ArrayList d;
    public final Bitmap e;
    public final boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:6:0x01dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public hc4(int i, k0c k0cVar, Context context) {
        super(context, k0cVar);
        SparseIntArray sparseIntArray;
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.f = i;
        ArrayList arrayList2 = new ArrayList();
        pk7 u1 = pk7.u1(znc.t0);
        if (i == 0) {
            arrayList2.add(new fc4(R.drawable.msg_stories_order, 20, wi6.M0(2131746533, null), wi6.M0(2131746532, null)));
            arrayList2.add(new fc4(R.drawable.msg_stories_stealth, 15, wi6.M0(2131746527, null), wi6.M0(2131746526, null)));
            arrayList2.add(new fc4(R.drawable.menu_quality_hd, 25, wi6.M0(2131746531, null), wi6.M0(2131746530, null)));
            arrayList2.add(new fc4(R.drawable.msg_stories_views, 16, wi6.M0(2131746525, null), wi6.M0(2131746524, null)));
            arrayList2.add(new fc4(R.drawable.msg_stories_timer, 17, wi6.M0(2131746537, null), wi6.M0(2131746536, null)));
            arrayList2.add(new fc4(R.drawable.msg_stories_save, 18, wi6.M0(2131746529, null), wi6.M0(2131746528, null)));
            arrayList2.add(new fc4(R.drawable.msg_stories_caption, 21, wi6.M0(2131746539, null), wi6.M0(2131746538, null)));
            arrayList2.add(new fc4(R.drawable.msg_stories_link, 19, wi6.M0(2131746535, null), wi6.M0(2131746534, null)));
        } else if (i == 1) {
            sparseIntArray = u1.H0;
            arrayList2.add(new fc4(R.drawable.menu_premium_location, 29, wi6.M0(2131746647, null), wi6.M0(2131746646, null)));
            arrayList2.add(new fc4(R.drawable.menu_premium_clock, 30, wi6.M0(2131746645, null), wi6.M0(2131746644, null)));
            arrayList2.add(new fc4(R.drawable.menu_quickreply, 31, wi6.M0(2131746643, null), wi6.M0(2131746642, null)));
            arrayList2.add(new fc4(R.drawable.menu_feature_status, 32, wi6.M0(2131746651, null), wi6.M0(2131746650, null)));
            arrayList2.add(new fc4(R.drawable.menu_premium_away, 33, wi6.M0(2131746658, null), wi6.M0(2131746657, null)));
            arrayList2.add(new fc4(R.drawable.menu_premium_chatbot, 34, wi6.M0(2131746653, null), wi6.M0(2131746652, null)));
            arrayList2.add(new fc4(R.drawable.menu_feature_intro, 36, wi6.M0(2131746649, null), wi6.M0(2131746648, null)));
            arrayList2.add(new fc4(R.drawable.menu_premium_chatlink, 37, wi6.M0(2131746656, null), wi6.M0(2131746655, null)));
            if (sparseIntArray != null) {
                Collections.sort(arrayList2, new p01(sparseIntArray, (byte) 5));
            }
            arrayList.add(new fc4(0));
            arrayList.addAll(arrayList2);
            arrayList.add(new fc4(2));
            Bitmap createBitmap = Bitmap.createBitmap(arrayList.size(), 1, Bitmap.Config.ARGB_8888);
            this.e = createBitmap;
            Canvas canvas = new Canvas(createBitmap);
            Paint paint = new Paint();
            paint.setShader(new LinearGradient(0.0f, 0.0f, createBitmap.getWidth(), 0.0f, new int[]{p0c.v0(null, p0c.uk, false), p0c.v0(null, p0c.vk, false), p0c.v0(null, p0c.wk, false), p0c.v0(null, p0c.xk, false)}, (float[]) null, Shader.TileMode.CLAMP));
            canvas.drawRect(0.0f, 0.0f, createBitmap.getWidth(), createBitmap.getHeight(), paint);
        }
        sparseIntArray = null;
        if (sparseIntArray != null) {
        }
        arrayList.add(new fc4(0));
        arrayList.addAll(arrayList2);
        arrayList.add(new fc4(2));
        Bitmap createBitmap2 = Bitmap.createBitmap(arrayList.size(), 1, Bitmap.Config.ARGB_8888);
        this.e = createBitmap2;
        Canvas canvas2 = new Canvas(createBitmap2);
        Paint paint2 = new Paint();
        paint2.setShader(new LinearGradient(0.0f, 0.0f, createBitmap2.getWidth(), 0.0f, new int[]{p0c.v0(null, p0c.uk, false), p0c.v0(null, p0c.vk, false), p0c.v0(null, p0c.wk, false), p0c.v0(null, p0c.xk, false)}, (float[]) null, Shader.TileMode.CLAMP));
        canvas2.drawRect(0.0f, 0.0f, createBitmap2.getWidth(), createBitmap2.getHeight(), paint2);
    }
}
