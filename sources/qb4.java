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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class qb4 extends oh0 {
    public final ArrayList d;
    public final Bitmap e;
    public final boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:6:0x01dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public qb4(int i, nvb nvbVar, Context context) {
        super(context, nvbVar);
        SparseIntArray sparseIntArray;
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.f = i;
        ArrayList arrayList2 = new ArrayList();
        qh7 s1 = qh7.s1(uic.t0);
        if (i == 0) {
            arrayList2.add(new ob4(R.drawable.msg_stories_order, 20, fg6.M0(2131746616, null), fg6.M0(2131746615, null)));
            arrayList2.add(new ob4(R.drawable.msg_stories_stealth, 15, fg6.M0(2131746610, null), fg6.M0(2131746609, null)));
            arrayList2.add(new ob4(R.drawable.menu_quality_hd, 25, fg6.M0(2131746614, null), fg6.M0(2131746613, null)));
            arrayList2.add(new ob4(R.drawable.msg_stories_views, 16, fg6.M0(2131746608, null), fg6.M0(2131746607, null)));
            arrayList2.add(new ob4(R.drawable.msg_stories_timer, 17, fg6.M0(2131746620, null), fg6.M0(2131746619, null)));
            arrayList2.add(new ob4(R.drawable.msg_stories_save, 18, fg6.M0(2131746612, null), fg6.M0(2131746611, null)));
            arrayList2.add(new ob4(R.drawable.msg_stories_caption, 21, fg6.M0(2131746622, null), fg6.M0(2131746621, null)));
            arrayList2.add(new ob4(R.drawable.msg_stories_link, 19, fg6.M0(2131746618, null), fg6.M0(2131746617, null)));
        } else if (i == 1) {
            sparseIntArray = s1.H0;
            arrayList2.add(new ob4(R.drawable.menu_premium_location, 29, fg6.M0(2131746730, null), fg6.M0(2131746729, null)));
            arrayList2.add(new ob4(R.drawable.menu_premium_clock, 30, fg6.M0(2131746728, null), fg6.M0(2131746727, null)));
            arrayList2.add(new ob4(R.drawable.menu_quickreply, 31, fg6.M0(2131746726, null), fg6.M0(2131746725, null)));
            arrayList2.add(new ob4(R.drawable.menu_feature_status, 32, fg6.M0(2131746734, null), fg6.M0(2131746733, null)));
            arrayList2.add(new ob4(R.drawable.menu_premium_away, 33, fg6.M0(2131746741, null), fg6.M0(2131746740, null)));
            arrayList2.add(new ob4(R.drawable.menu_premium_chatbot, 34, fg6.M0(2131746736, null), fg6.M0(2131746735, null)));
            arrayList2.add(new ob4(R.drawable.menu_feature_intro, 36, fg6.M0(2131746732, null), fg6.M0(2131746731, null)));
            arrayList2.add(new ob4(R.drawable.menu_premium_chatlink, 37, fg6.M0(2131746739, null), fg6.M0(2131746738, null)));
            if (sparseIntArray != null) {
                Collections.sort(arrayList2, new n01(sparseIntArray, (byte) 5));
            }
            arrayList.add(new ob4(0));
            arrayList.addAll(arrayList2);
            arrayList.add(new ob4(2));
            Bitmap createBitmap = Bitmap.createBitmap(arrayList.size(), 1, Bitmap.Config.ARGB_8888);
            this.e = createBitmap;
            Canvas canvas = new Canvas(createBitmap);
            Paint paint = new Paint();
            paint.setShader(new LinearGradient(0.0f, 0.0f, createBitmap.getWidth(), 0.0f, new int[]{svb.x0(null, svb.Ak, false), svb.x0(null, svb.Bk, false), svb.x0(null, svb.Ck, false), svb.x0(null, svb.Dk, false)}, (float[]) null, Shader.TileMode.CLAMP));
            canvas.drawRect(0.0f, 0.0f, createBitmap.getWidth(), createBitmap.getHeight(), paint);
        }
        sparseIntArray = null;
        if (sparseIntArray != null) {
        }
        arrayList.add(new ob4(0));
        arrayList.addAll(arrayList2);
        arrayList.add(new ob4(2));
        Bitmap createBitmap2 = Bitmap.createBitmap(arrayList.size(), 1, Bitmap.Config.ARGB_8888);
        this.e = createBitmap2;
        Canvas canvas2 = new Canvas(createBitmap2);
        Paint paint2 = new Paint();
        paint2.setShader(new LinearGradient(0.0f, 0.0f, createBitmap2.getWidth(), 0.0f, new int[]{svb.x0(null, svb.Ak, false), svb.x0(null, svb.Bk, false), svb.x0(null, svb.Ck, false), svb.x0(null, svb.Dk, false)}, (float[]) null, Shader.TileMode.CLAMP));
        canvas2.drawRect(0.0f, 0.0f, createBitmap2.getWidth(), createBitmap2.getHeight(), paint2);
    }
}
