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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class j94 extends ei0 {
    public final ArrayList d;
    public final Bitmap e;
    public final boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:6:0x01dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public j94(int i, ave aveVar, Context context) {
        super(context, aveVar);
        SparseIntArray sparseIntArray;
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.f = i;
        ArrayList arrayList2 = new ArrayList();
        rd7 w1 = rd7.w1(yhf.w0);
        if (i == 0) {
            arrayList2.add(new h94(R.drawable.msg_stories_order, 20, md6.M0(2131746472, null), md6.M0(2131746471, null)));
            arrayList2.add(new h94(R.drawable.msg_stories_stealth, 15, md6.M0(2131746466, null), md6.M0(2131746465, null)));
            arrayList2.add(new h94(R.drawable.menu_quality_hd, 25, md6.M0(2131746470, null), md6.M0(2131746469, null)));
            arrayList2.add(new h94(R.drawable.msg_stories_views, 16, md6.M0(2131746464, null), md6.M0(2131746463, null)));
            arrayList2.add(new h94(R.drawable.msg_stories_timer, 17, md6.M0(2131746476, null), md6.M0(2131746475, null)));
            arrayList2.add(new h94(R.drawable.msg_stories_save, 18, md6.M0(2131746468, null), md6.M0(2131746467, null)));
            arrayList2.add(new h94(R.drawable.msg_stories_caption, 21, md6.M0(2131746478, null), md6.M0(2131746477, null)));
            arrayList2.add(new h94(R.drawable.msg_stories_link, 19, md6.M0(2131746474, null), md6.M0(2131746473, null)));
        } else if (i == 1) {
            sparseIntArray = w1.K0;
            arrayList2.add(new h94(R.drawable.menu_premium_location, 29, md6.M0(2131746586, null), md6.M0(2131746585, null)));
            arrayList2.add(new h94(R.drawable.menu_premium_clock, 30, md6.M0(2131746584, null), md6.M0(2131746583, null)));
            arrayList2.add(new h94(R.drawable.menu_quickreply, 31, md6.M0(2131746582, null), md6.M0(2131746581, null)));
            arrayList2.add(new h94(R.drawable.menu_feature_status, 32, md6.M0(2131746590, null), md6.M0(2131746589, null)));
            arrayList2.add(new h94(R.drawable.menu_premium_away, 33, md6.M0(2131746597, null), md6.M0(2131746596, null)));
            arrayList2.add(new h94(R.drawable.menu_premium_chatbot, 34, md6.M0(2131746592, null), md6.M0(2131746591, null)));
            arrayList2.add(new h94(R.drawable.menu_feature_intro, 36, md6.M0(2131746588, null), md6.M0(2131746587, null)));
            arrayList2.add(new h94(R.drawable.menu_premium_chatlink, 37, md6.M0(2131746595, null), md6.M0(2131746594, null)));
            if (sparseIntArray != null) {
                Collections.sort(arrayList2, new l01(sparseIntArray, (byte) 5));
            }
            arrayList.add(new h94(0));
            arrayList.addAll(arrayList2);
            arrayList.add(new h94(2));
            Bitmap createBitmap = Bitmap.createBitmap(arrayList.size(), 1, Bitmap.Config.ARGB_8888);
            this.e = createBitmap;
            Canvas canvas = new Canvas(createBitmap);
            Paint paint = new Paint();
            paint.setShader(new LinearGradient(0.0f, 0.0f, createBitmap.getWidth(), 0.0f, new int[]{eve.v0(null, eve.uk, false), eve.v0(null, eve.vk, false), eve.v0(null, eve.wk, false), eve.v0(null, eve.xk, false)}, (float[]) null, Shader.TileMode.CLAMP));
            canvas.drawRect(0.0f, 0.0f, createBitmap.getWidth(), createBitmap.getHeight(), paint);
        }
        sparseIntArray = null;
        if (sparseIntArray != null) {
        }
        arrayList.add(new h94(0));
        arrayList.addAll(arrayList2);
        arrayList.add(new h94(2));
        Bitmap createBitmap2 = Bitmap.createBitmap(arrayList.size(), 1, Bitmap.Config.ARGB_8888);
        this.e = createBitmap2;
        Canvas canvas2 = new Canvas(createBitmap2);
        Paint paint2 = new Paint();
        paint2.setShader(new LinearGradient(0.0f, 0.0f, createBitmap2.getWidth(), 0.0f, new int[]{eve.v0(null, eve.uk, false), eve.v0(null, eve.vk, false), eve.v0(null, eve.wk, false), eve.v0(null, eve.xk, false)}, (float[]) null, Shader.TileMode.CLAMP));
        canvas2.drawRect(0.0f, 0.0f, createBitmap2.getWidth(), createBitmap2.getHeight(), paint2);
    }
}
