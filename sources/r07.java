// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.IOException;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class r07 extends df9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public final /* synthetic */ s07 r;

    public r07(s07 s07Var) {
        this.r = s07Var;
        Context context = s07Var.n;
        this.d = LayoutInflater.from(context);
        this.e = p2f.d(context, R.attr.mediaRouteDefaultIconDrawable);
        this.f = p2f.d(context, R.attr.mediaRouteTvIconDrawable);
        this.h = p2f.d(context, R.attr.mediaRouteSpeakerIconDrawable);
        this.n = p2f.d(context, R.attr.mediaRouteSpeakerGroupIconDrawable);
        D();
    }

    public final void D() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        s07 s07Var = this.r;
        arrayList.add(new p07(s07Var.n.getString(R.string.mr_chooser_title)));
        ArrayList arrayList2 = s07Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(new p07((p17) obj));
        }
        f();
    }

    @Override // df9
    public final int b() {
        return this.c.size();
    }

    @Override // df9
    public final int d(int i) {
        return ((p07) this.c.get(i)).b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0054, code lost:
    
        if (r1 != null) goto L25;
     */
    @Override // df9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(zf9 zf9Var, int i) {
        Drawable createFromStream;
        int d = d(i);
        p07 p07Var = (p07) this.c.get(i);
        byte b = 1;
        if (d == 1) {
            ((o07) zf9Var).v.setText(p07Var.a.toString());
            return;
        }
        if (d != 2) {
            Log.w("RecyclerAdapter", "Cannot bind item to ViewHolder because of wrong view type");
            return;
        }
        q07 q07Var = (q07) zf9Var;
        p17 p17Var = (p17) p07Var.a;
        View view = q07Var.v;
        view.setVisibility(0);
        q07Var.x.setVisibility(4);
        view.setOnClickListener(new gf3(q07Var, p17Var, b));
        q07Var.y.setText(p17Var.d);
        ImageView imageView = q07Var.w;
        r07 r07Var = q07Var.z;
        Uri uri = p17Var.f;
        if (uri != null) {
            try {
                createFromStream = Drawable.createFromStream(r07Var.r.n.getContentResolver().openInputStream(uri), null);
            } catch (IOException e) {
                Log.w("RecyclerAdapter", "Failed to load " + uri, e);
            }
        }
        int i2 = p17Var.n;
        createFromStream = i2 != 1 ? i2 != 2 ? p17Var.e() ? r07Var.n : r07Var.e : r07Var.h : r07Var.f;
        imageView.setImageDrawable(createFromStream);
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i == 2) {
                return new q07(this, layoutInflater.inflate(R.layout.mr_picker_route_item, viewGroup, false));
            }
            xpb.b();
            return null;
        }
        View inflate = layoutInflater.inflate(R.layout.mr_picker_header_item, viewGroup, false);
        o07 o07Var = new o07(inflate);
        o07Var.v = (TextView) inflate.findViewById(R.id.mr_picker_header_name);
        return o07Var;
    }
}
