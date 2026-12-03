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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class mb4 extends jh0 {
    public final ArrayList d;
    public final Bitmap e;
    public final boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:6:0x01dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public mb4(int i, rtb rtbVar, Context context) {
        super(context, rtbVar);
        SparseIntArray sparseIntArray;
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.f = i;
        ArrayList arrayList2 = new ArrayList();
        yg7 s1 = yg7.s1(xgc.t0);
        if (i == 0) {
            arrayList2.add(new kb4(R.drawable.msg_stories_order, 20, of6.M0(2131746655, null), of6.M0(2131746654, null)));
            arrayList2.add(new kb4(R.drawable.msg_stories_stealth, 15, of6.M0(2131746649, null), of6.M0(2131746648, null)));
            arrayList2.add(new kb4(R.drawable.menu_quality_hd, 25, of6.M0(2131746653, null), of6.M0(2131746652, null)));
            arrayList2.add(new kb4(R.drawable.msg_stories_views, 16, of6.M0(2131746647, null), of6.M0(2131746646, null)));
            arrayList2.add(new kb4(R.drawable.msg_stories_timer, 17, of6.M0(2131746659, null), of6.M0(2131746658, null)));
            arrayList2.add(new kb4(R.drawable.msg_stories_save, 18, of6.M0(2131746651, null), of6.M0(2131746650, null)));
            arrayList2.add(new kb4(R.drawable.msg_stories_caption, 21, of6.M0(2131746661, null), of6.M0(2131746660, null)));
            arrayList2.add(new kb4(R.drawable.msg_stories_link, 19, of6.M0(2131746657, null), of6.M0(2131746656, null)));
        } else if (i == 1) {
            sparseIntArray = s1.F0;
            arrayList2.add(new kb4(R.drawable.menu_premium_location, 29, of6.M0(2131746769, null), of6.M0(2131746768, null)));
            arrayList2.add(new kb4(R.drawable.menu_premium_clock, 30, of6.M0(2131746767, null), of6.M0(2131746766, null)));
            arrayList2.add(new kb4(R.drawable.menu_quickreply, 31, of6.M0(2131746765, null), of6.M0(2131746764, null)));
            arrayList2.add(new kb4(R.drawable.menu_feature_status, 32, of6.M0(2131746773, null), of6.M0(2131746772, null)));
            arrayList2.add(new kb4(R.drawable.menu_premium_away, 33, of6.M0(2131746780, null), of6.M0(2131746779, null)));
            arrayList2.add(new kb4(R.drawable.menu_premium_chatbot, 34, of6.M0(2131746775, null), of6.M0(2131746774, null)));
            arrayList2.add(new kb4(R.drawable.menu_feature_intro, 36, of6.M0(2131746771, null), of6.M0(2131746770, null)));
            arrayList2.add(new kb4(R.drawable.menu_premium_chatlink, 37, of6.M0(2131746778, null), of6.M0(2131746777, null)));
            if (sparseIntArray != null) {
                Collections.sort(arrayList2, new h01(sparseIntArray, (byte) 5));
            }
            arrayList.add(new kb4(0));
            arrayList.addAll(arrayList2);
            arrayList.add(new kb4(2));
            Bitmap createBitmap = Bitmap.createBitmap(arrayList.size(), 1, Bitmap.Config.ARGB_8888);
            this.e = createBitmap;
            Canvas canvas = new Canvas(createBitmap);
            Paint paint = new Paint();
            paint.setShader(new LinearGradient(0.0f, 0.0f, createBitmap.getWidth(), 0.0f, new int[]{wtb.w0(null, wtb.Ck, false), wtb.w0(null, wtb.Dk, false), wtb.w0(null, wtb.Ek, false), wtb.w0(null, wtb.Fk, false)}, (float[]) null, Shader.TileMode.CLAMP));
            canvas.drawRect(0.0f, 0.0f, createBitmap.getWidth(), createBitmap.getHeight(), paint);
        }
        sparseIntArray = null;
        if (sparseIntArray != null) {
        }
        arrayList.add(new kb4(0));
        arrayList.addAll(arrayList2);
        arrayList.add(new kb4(2));
        Bitmap createBitmap2 = Bitmap.createBitmap(arrayList.size(), 1, Bitmap.Config.ARGB_8888);
        this.e = createBitmap2;
        Canvas canvas2 = new Canvas(createBitmap2);
        Paint paint2 = new Paint();
        paint2.setShader(new LinearGradient(0.0f, 0.0f, createBitmap2.getWidth(), 0.0f, new int[]{wtb.w0(null, wtb.Ck, false), wtb.w0(null, wtb.Dk, false), wtb.w0(null, wtb.Ek, false), wtb.w0(null, wtb.Fk, false)}, (float[]) null, Shader.TileMode.CLAMP));
        canvas2.drawRect(0.0f, 0.0f, createBitmap2.getWidth(), createBitmap2.getHeight(), paint2);
    }
}
