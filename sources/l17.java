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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class l17 extends fg9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public final /* synthetic */ m17 r;

    public l17(m17 m17Var) {
        this.r = m17Var;
        Context context = m17Var.n;
        this.d = LayoutInflater.from(context);
        this.e = j4f.d(context, R.attr.mediaRouteDefaultIconDrawable);
        this.f = j4f.d(context, R.attr.mediaRouteTvIconDrawable);
        this.h = j4f.d(context, R.attr.mediaRouteSpeakerIconDrawable);
        this.n = j4f.d(context, R.attr.mediaRouteSpeakerGroupIconDrawable);
        D();
    }

    public final void D() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        m17 m17Var = this.r;
        arrayList.add(new j17(m17Var.n.getString(R.string.mr_chooser_title)));
        ArrayList arrayList2 = m17Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(new j17((j27) obj));
        }
        f();
    }

    @Override // fg9
    public final int b() {
        return this.c.size();
    }

    @Override // fg9
    public final int d(int i) {
        return ((j17) this.c.get(i)).b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0054, code lost:
    
        if (r1 != null) goto L25;
     */
    @Override // fg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(bh9 bh9Var, int i) {
        Drawable createFromStream;
        int d = d(i);
        j17 j17Var = (j17) this.c.get(i);
        byte b = 1;
        if (d == 1) {
            ((i17) bh9Var).v.setText(j17Var.a.toString());
            return;
        }
        if (d != 2) {
            Log.w("RecyclerAdapter", "Cannot bind item to ViewHolder because of wrong view type");
            return;
        }
        k17 k17Var = (k17) bh9Var;
        j27 j27Var = (j27) j17Var.a;
        View view = k17Var.v;
        view.setVisibility(0);
        k17Var.x.setVisibility(4);
        view.setOnClickListener(new tf3(k17Var, j27Var, b));
        k17Var.y.setText(j27Var.d);
        ImageView imageView = k17Var.w;
        l17 l17Var = k17Var.z;
        Uri uri = j27Var.f;
        if (uri != null) {
            try {
                createFromStream = Drawable.createFromStream(l17Var.r.n.getContentResolver().openInputStream(uri), null);
            } catch (IOException e) {
                Log.w("RecyclerAdapter", "Failed to load " + uri, e);
            }
        }
        int i2 = j27Var.n;
        createFromStream = i2 != 1 ? i2 != 2 ? j27Var.e() ? l17Var.n : l17Var.e : l17Var.h : l17Var.f;
        imageView.setImageDrawable(createFromStream);
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i == 2) {
                return new k17(this, layoutInflater.inflate(R.layout.mr_picker_route_item, viewGroup, false));
            }
            irb.a();
            return null;
        }
        View inflate = layoutInflater.inflate(R.layout.mr_picker_header_item, viewGroup, false);
        i17 i17Var = new i17(inflate);
        i17Var.v = (TextView) inflate.findViewById(R.id.mr_picker_header_name);
        return i17Var;
    }
}
