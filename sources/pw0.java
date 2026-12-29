// default package

import android.app.DownloadManager;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Environment;
import android.view.View;
import android.webkit.URLUtil;
import android.webkit.WebView;
import java.net.URLDecoder;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class pw0 implements View.OnLongClickListener {
    public final /* synthetic */ dx0 a;

    public pw0(dx0 dx0Var) {
        this.a = dx0Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        WebView.HitTestResult hitTestResult = this.a.getHitTestResult();
        final byte b = 0;
        final byte b2 = 1;
        if (hitTestResult.getType() == 7) {
            final String extra = hitTestResult.getExtra();
            nm.h3(new Runnable(this) { // from class: nw0
                public final /* synthetic */ pw0 b;

                {
                    this.b = this;
                }

                /* JADX WARN: Can't wrap try/catch for region: R(8:22|23|24|(4:28|30|31|32)|37|30|31|32) */
                /* JADX WARN: Code restructure failed: missing block: B:35:0x00ae, code lost:
                
                    r4 = e;
                 */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void run() {
                    String str;
                    String str2;
                    Uri parse;
                    String str3;
                    String str4;
                    byte b3 = b;
                    final String str5 = extra;
                    final pw0 pw0Var = this.b;
                    final byte b4 = 0;
                    final byte b5 = 1;
                    switch (b3) {
                        case 0:
                            dx0 dx0Var = pw0Var.a;
                            dz0 h = y69.h(1, null, dx0Var.getContext(), false);
                            try {
                                parse = Uri.parse(str5);
                            } catch (Exception e) {
                                try {
                                    ug4.g(e, false);
                                } catch (Exception e2) {
                                    e = e2;
                                    str = str5;
                                    ug4.g(e, true);
                                    str2 = str;
                                    h.T = true;
                                    h.R = str2;
                                    h.S = false;
                                    CharSequence[] charSequenceArr = {fj6.M0(2131747324, null), fj6.M0(2131747326, null), fj6.M0(2131751690, null)};
                                    DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: ow0
                                        @Override // android.content.DialogInterface.OnClickListener
                                        public final void onClick(DialogInterface dialogInterface, int i) {
                                            byte b6 = b5;
                                            String str6 = str5;
                                            pw0 pw0Var2 = pw0Var;
                                            switch (b6) {
                                                case 0:
                                                    dx0 dx0Var2 = pw0Var2.a;
                                                    if (i != 0) {
                                                        if (i != 1) {
                                                            if (i == 2) {
                                                                nm.g(str6);
                                                                hx0 hx0Var = dx0Var2.U;
                                                                if (hx0Var != null) {
                                                                    new v41(hx0Var, hx0Var.e).k(false).k(true);
                                                                    break;
                                                                }
                                                            }
                                                        } else {
                                                            try {
                                                                String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                                if (guessFileName == null) {
                                                                    guessFileName = "image.png";
                                                                }
                                                                DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                                request.setMimeType("image/*");
                                                                request.setDescription(fj6.M0(2131742239, null));
                                                                request.setNotificationVisibility(1);
                                                                request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                                DownloadManager downloadManager = (DownloadManager) dx0Var2.getContext().getSystemService("download");
                                                                if (downloadManager != null) {
                                                                    downloadManager.enqueue(request);
                                                                }
                                                                hx0 hx0Var2 = dx0Var2.U;
                                                                if (hx0Var2 != null) {
                                                                    new v41(hx0Var2, hx0Var2.e).Q(R.raw.ic_download, 36, nm.X2(fj6.a0(null, null, 2131742238, guessFileName))).k(true);
                                                                    break;
                                                                }
                                                            } catch (Exception e3) {
                                                                ug4.g(e3, true);
                                                                return;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                            intent.putExtra("create_new_tab", true);
                                                            intent.putExtra("com.android.browser.application_id", dx0Var2.getContext().getPackageName());
                                                            dx0Var2.getContext().startActivity(intent);
                                                            break;
                                                        } catch (Exception e4) {
                                                            ug4.g(e4, true);
                                                            dx0Var2.loadUrl(str6);
                                                            return;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    dx0 dx0Var3 = pw0Var2.a;
                                                    if (i != 0) {
                                                        if (i != 1) {
                                                            if (i == 2) {
                                                                nm.g(str6);
                                                                hx0 hx0Var3 = dx0Var3.U;
                                                                if (hx0Var3 != null) {
                                                                    new v41(hx0Var3, hx0Var3.e).k(false).k(true);
                                                                    break;
                                                                }
                                                            }
                                                        } else {
                                                            try {
                                                                Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                                intent2.putExtra("create_new_tab", true);
                                                                intent2.putExtra("com.android.browser.application_id", dx0Var3.getContext().getPackageName());
                                                                dx0Var3.getContext().startActivity(intent2);
                                                                break;
                                                            } catch (Exception e5) {
                                                                ug4.g(e5, true);
                                                                dx0Var3.loadUrl(str6);
                                                                return;
                                                            }
                                                        }
                                                    } else {
                                                        dx0Var3.loadUrl(str6);
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    };
                                    h.O = charSequenceArr;
                                    h.N = onClickListener;
                                    h.show();
                                    dx0Var.J = h;
                                    return;
                                }
                            }
                            if (parse != null && !parse.getScheme().equalsIgnoreCase("data")) {
                                str = f21.x(parse, null, null, f21.a(parse.getHost()), null);
                                str2 = URLDecoder.decode(str.replaceAll("\\+", "%2b"), "UTF-8");
                                h.T = true;
                                h.R = str2;
                                h.S = false;
                                CharSequence[] charSequenceArr2 = {fj6.M0(2131747324, null), fj6.M0(2131747326, null), fj6.M0(2131751690, null)};
                                DialogInterface.OnClickListener onClickListener2 = new DialogInterface.OnClickListener() { // from class: ow0
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i) {
                                        byte b6 = b5;
                                        String str6 = str5;
                                        pw0 pw0Var2 = pw0Var;
                                        switch (b6) {
                                            case 0:
                                                dx0 dx0Var2 = pw0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            nm.g(str6);
                                                            hx0 hx0Var = dx0Var2.U;
                                                            if (hx0Var != null) {
                                                                new v41(hx0Var, hx0Var.e).k(false).k(true);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                            if (guessFileName == null) {
                                                                guessFileName = "image.png";
                                                            }
                                                            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                            request.setMimeType("image/*");
                                                            request.setDescription(fj6.M0(2131742239, null));
                                                            request.setNotificationVisibility(1);
                                                            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                            DownloadManager downloadManager = (DownloadManager) dx0Var2.getContext().getSystemService("download");
                                                            if (downloadManager != null) {
                                                                downloadManager.enqueue(request);
                                                            }
                                                            hx0 hx0Var2 = dx0Var2.U;
                                                            if (hx0Var2 != null) {
                                                                new v41(hx0Var2, hx0Var2.e).Q(R.raw.ic_download, 36, nm.X2(fj6.a0(null, null, 2131742238, guessFileName))).k(true);
                                                                break;
                                                            }
                                                        } catch (Exception e3) {
                                                            ug4.g(e3, true);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent.putExtra("create_new_tab", true);
                                                        intent.putExtra("com.android.browser.application_id", dx0Var2.getContext().getPackageName());
                                                        dx0Var2.getContext().startActivity(intent);
                                                        break;
                                                    } catch (Exception e4) {
                                                        ug4.g(e4, true);
                                                        dx0Var2.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                                break;
                                            default:
                                                dx0 dx0Var3 = pw0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            nm.g(str6);
                                                            hx0 hx0Var3 = dx0Var3.U;
                                                            if (hx0Var3 != null) {
                                                                new v41(hx0Var3, hx0Var3.e).k(false).k(true);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                            intent2.putExtra("create_new_tab", true);
                                                            intent2.putExtra("com.android.browser.application_id", dx0Var3.getContext().getPackageName());
                                                            dx0Var3.getContext().startActivity(intent2);
                                                            break;
                                                        } catch (Exception e5) {
                                                            ug4.g(e5, true);
                                                            dx0Var3.loadUrl(str6);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    dx0Var3.loadUrl(str6);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                };
                                h.O = charSequenceArr2;
                                h.N = onClickListener2;
                                h.show();
                                dx0Var.J = h;
                            }
                            str = str5;
                            str2 = URLDecoder.decode(str.replaceAll("\\+", "%2b"), "UTF-8");
                            h.T = true;
                            h.R = str2;
                            h.S = false;
                            CharSequence[] charSequenceArr22 = {fj6.M0(2131747324, null), fj6.M0(2131747326, null), fj6.M0(2131751690, null)};
                            DialogInterface.OnClickListener onClickListener22 = new DialogInterface.OnClickListener() { // from class: ow0
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i) {
                                    byte b6 = b5;
                                    String str6 = str5;
                                    pw0 pw0Var2 = pw0Var;
                                    switch (b6) {
                                        case 0:
                                            dx0 dx0Var2 = pw0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        nm.g(str6);
                                                        hx0 hx0Var = dx0Var2.U;
                                                        if (hx0Var != null) {
                                                            new v41(hx0Var, hx0Var.e).k(false).k(true);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                        if (guessFileName == null) {
                                                            guessFileName = "image.png";
                                                        }
                                                        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                        request.setMimeType("image/*");
                                                        request.setDescription(fj6.M0(2131742239, null));
                                                        request.setNotificationVisibility(1);
                                                        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                        DownloadManager downloadManager = (DownloadManager) dx0Var2.getContext().getSystemService("download");
                                                        if (downloadManager != null) {
                                                            downloadManager.enqueue(request);
                                                        }
                                                        hx0 hx0Var2 = dx0Var2.U;
                                                        if (hx0Var2 != null) {
                                                            new v41(hx0Var2, hx0Var2.e).Q(R.raw.ic_download, 36, nm.X2(fj6.a0(null, null, 2131742238, guessFileName))).k(true);
                                                            break;
                                                        }
                                                    } catch (Exception e3) {
                                                        ug4.g(e3, true);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                    intent.putExtra("create_new_tab", true);
                                                    intent.putExtra("com.android.browser.application_id", dx0Var2.getContext().getPackageName());
                                                    dx0Var2.getContext().startActivity(intent);
                                                    break;
                                                } catch (Exception e4) {
                                                    ug4.g(e4, true);
                                                    dx0Var2.loadUrl(str6);
                                                    return;
                                                }
                                            }
                                            break;
                                        default:
                                            dx0 dx0Var3 = pw0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        nm.g(str6);
                                                        hx0 hx0Var3 = dx0Var3.U;
                                                        if (hx0Var3 != null) {
                                                            new v41(hx0Var3, hx0Var3.e).k(false).k(true);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent2.putExtra("create_new_tab", true);
                                                        intent2.putExtra("com.android.browser.application_id", dx0Var3.getContext().getPackageName());
                                                        dx0Var3.getContext().startActivity(intent2);
                                                        break;
                                                    } catch (Exception e5) {
                                                        ug4.g(e5, true);
                                                        dx0Var3.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                dx0Var3.loadUrl(str6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            h.O = charSequenceArr22;
                            h.N = onClickListener22;
                            h.show();
                            dx0Var.J = h;
                            break;
                        default:
                            dx0 dx0Var2 = pw0Var.a;
                            dz0 h2 = y69.h(1, null, dx0Var2.getContext(), false);
                            try {
                                Uri parse2 = Uri.parse(str5);
                                str3 = f21.x(parse2, null, null, f21.a(parse2.getHost()), null);
                            } catch (Exception e3) {
                                try {
                                    ug4.g(e3, false);
                                    str3 = str5;
                                } catch (Exception e4) {
                                    e = e4;
                                    str3 = str5;
                                    ug4.g(e, true);
                                    str4 = str3;
                                    h2.T = true;
                                    h2.R = str4;
                                    h2.S = false;
                                    CharSequence[] charSequenceArr3 = {fj6.M0(2131747326, null), fj6.M0(2131754934, null), fj6.M0(2131751685, null)};
                                    DialogInterface.OnClickListener onClickListener3 = new DialogInterface.OnClickListener() { // from class: ow0
                                        @Override // android.content.DialogInterface.OnClickListener
                                        public final void onClick(DialogInterface dialogInterface, int i) {
                                            byte b6 = b4;
                                            String str6 = str5;
                                            pw0 pw0Var2 = pw0Var;
                                            switch (b6) {
                                                case 0:
                                                    dx0 dx0Var22 = pw0Var2.a;
                                                    if (i != 0) {
                                                        if (i != 1) {
                                                            if (i == 2) {
                                                                nm.g(str6);
                                                                hx0 hx0Var = dx0Var22.U;
                                                                if (hx0Var != null) {
                                                                    new v41(hx0Var, hx0Var.e).k(false).k(true);
                                                                    break;
                                                                }
                                                            }
                                                        } else {
                                                            try {
                                                                String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                                if (guessFileName == null) {
                                                                    guessFileName = "image.png";
                                                                }
                                                                DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                                request.setMimeType("image/*");
                                                                request.setDescription(fj6.M0(2131742239, null));
                                                                request.setNotificationVisibility(1);
                                                                request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                                DownloadManager downloadManager = (DownloadManager) dx0Var22.getContext().getSystemService("download");
                                                                if (downloadManager != null) {
                                                                    downloadManager.enqueue(request);
                                                                }
                                                                hx0 hx0Var2 = dx0Var22.U;
                                                                if (hx0Var2 != null) {
                                                                    new v41(hx0Var2, hx0Var2.e).Q(R.raw.ic_download, 36, nm.X2(fj6.a0(null, null, 2131742238, guessFileName))).k(true);
                                                                    break;
                                                                }
                                                            } catch (Exception e32) {
                                                                ug4.g(e32, true);
                                                                return;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                            intent.putExtra("create_new_tab", true);
                                                            intent.putExtra("com.android.browser.application_id", dx0Var22.getContext().getPackageName());
                                                            dx0Var22.getContext().startActivity(intent);
                                                            break;
                                                        } catch (Exception e42) {
                                                            ug4.g(e42, true);
                                                            dx0Var22.loadUrl(str6);
                                                            return;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    dx0 dx0Var3 = pw0Var2.a;
                                                    if (i != 0) {
                                                        if (i != 1) {
                                                            if (i == 2) {
                                                                nm.g(str6);
                                                                hx0 hx0Var3 = dx0Var3.U;
                                                                if (hx0Var3 != null) {
                                                                    new v41(hx0Var3, hx0Var3.e).k(false).k(true);
                                                                    break;
                                                                }
                                                            }
                                                        } else {
                                                            try {
                                                                Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                                intent2.putExtra("create_new_tab", true);
                                                                intent2.putExtra("com.android.browser.application_id", dx0Var3.getContext().getPackageName());
                                                                dx0Var3.getContext().startActivity(intent2);
                                                                break;
                                                            } catch (Exception e5) {
                                                                ug4.g(e5, true);
                                                                dx0Var3.loadUrl(str6);
                                                                return;
                                                            }
                                                        }
                                                    } else {
                                                        dx0Var3.loadUrl(str6);
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    };
                                    h2.O = charSequenceArr3;
                                    h2.N = onClickListener3;
                                    h2.show();
                                    dx0Var2.J = h2;
                                }
                            }
                            try {
                                str4 = URLDecoder.decode(str3.replaceAll("\\+", "%2b"), "UTF-8");
                            } catch (Exception e5) {
                                e = e5;
                                ug4.g(e, true);
                                str4 = str3;
                                h2.T = true;
                                h2.R = str4;
                                h2.S = false;
                                CharSequence[] charSequenceArr32 = {fj6.M0(2131747326, null), fj6.M0(2131754934, null), fj6.M0(2131751685, null)};
                                DialogInterface.OnClickListener onClickListener32 = new DialogInterface.OnClickListener() { // from class: ow0
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i) {
                                        byte b6 = b4;
                                        String str6 = str5;
                                        pw0 pw0Var2 = pw0Var;
                                        switch (b6) {
                                            case 0:
                                                dx0 dx0Var22 = pw0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            nm.g(str6);
                                                            hx0 hx0Var = dx0Var22.U;
                                                            if (hx0Var != null) {
                                                                new v41(hx0Var, hx0Var.e).k(false).k(true);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                            if (guessFileName == null) {
                                                                guessFileName = "image.png";
                                                            }
                                                            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                            request.setMimeType("image/*");
                                                            request.setDescription(fj6.M0(2131742239, null));
                                                            request.setNotificationVisibility(1);
                                                            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                            DownloadManager downloadManager = (DownloadManager) dx0Var22.getContext().getSystemService("download");
                                                            if (downloadManager != null) {
                                                                downloadManager.enqueue(request);
                                                            }
                                                            hx0 hx0Var2 = dx0Var22.U;
                                                            if (hx0Var2 != null) {
                                                                new v41(hx0Var2, hx0Var2.e).Q(R.raw.ic_download, 36, nm.X2(fj6.a0(null, null, 2131742238, guessFileName))).k(true);
                                                                break;
                                                            }
                                                        } catch (Exception e32) {
                                                            ug4.g(e32, true);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent.putExtra("create_new_tab", true);
                                                        intent.putExtra("com.android.browser.application_id", dx0Var22.getContext().getPackageName());
                                                        dx0Var22.getContext().startActivity(intent);
                                                        break;
                                                    } catch (Exception e42) {
                                                        ug4.g(e42, true);
                                                        dx0Var22.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                                break;
                                            default:
                                                dx0 dx0Var3 = pw0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            nm.g(str6);
                                                            hx0 hx0Var3 = dx0Var3.U;
                                                            if (hx0Var3 != null) {
                                                                new v41(hx0Var3, hx0Var3.e).k(false).k(true);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                            intent2.putExtra("create_new_tab", true);
                                                            intent2.putExtra("com.android.browser.application_id", dx0Var3.getContext().getPackageName());
                                                            dx0Var3.getContext().startActivity(intent2);
                                                            break;
                                                        } catch (Exception e52) {
                                                            ug4.g(e52, true);
                                                            dx0Var3.loadUrl(str6);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    dx0Var3.loadUrl(str6);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                };
                                h2.O = charSequenceArr32;
                                h2.N = onClickListener32;
                                h2.show();
                                dx0Var2.J = h2;
                            }
                            h2.T = true;
                            h2.R = str4;
                            h2.S = false;
                            CharSequence[] charSequenceArr322 = {fj6.M0(2131747326, null), fj6.M0(2131754934, null), fj6.M0(2131751685, null)};
                            DialogInterface.OnClickListener onClickListener322 = new DialogInterface.OnClickListener() { // from class: ow0
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i) {
                                    byte b6 = b4;
                                    String str6 = str5;
                                    pw0 pw0Var2 = pw0Var;
                                    switch (b6) {
                                        case 0:
                                            dx0 dx0Var22 = pw0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        nm.g(str6);
                                                        hx0 hx0Var = dx0Var22.U;
                                                        if (hx0Var != null) {
                                                            new v41(hx0Var, hx0Var.e).k(false).k(true);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                        if (guessFileName == null) {
                                                            guessFileName = "image.png";
                                                        }
                                                        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                        request.setMimeType("image/*");
                                                        request.setDescription(fj6.M0(2131742239, null));
                                                        request.setNotificationVisibility(1);
                                                        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                        DownloadManager downloadManager = (DownloadManager) dx0Var22.getContext().getSystemService("download");
                                                        if (downloadManager != null) {
                                                            downloadManager.enqueue(request);
                                                        }
                                                        hx0 hx0Var2 = dx0Var22.U;
                                                        if (hx0Var2 != null) {
                                                            new v41(hx0Var2, hx0Var2.e).Q(R.raw.ic_download, 36, nm.X2(fj6.a0(null, null, 2131742238, guessFileName))).k(true);
                                                            break;
                                                        }
                                                    } catch (Exception e32) {
                                                        ug4.g(e32, true);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                    intent.putExtra("create_new_tab", true);
                                                    intent.putExtra("com.android.browser.application_id", dx0Var22.getContext().getPackageName());
                                                    dx0Var22.getContext().startActivity(intent);
                                                    break;
                                                } catch (Exception e42) {
                                                    ug4.g(e42, true);
                                                    dx0Var22.loadUrl(str6);
                                                    return;
                                                }
                                            }
                                            break;
                                        default:
                                            dx0 dx0Var3 = pw0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        nm.g(str6);
                                                        hx0 hx0Var3 = dx0Var3.U;
                                                        if (hx0Var3 != null) {
                                                            new v41(hx0Var3, hx0Var3.e).k(false).k(true);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent2.putExtra("create_new_tab", true);
                                                        intent2.putExtra("com.android.browser.application_id", dx0Var3.getContext().getPackageName());
                                                        dx0Var3.getContext().startActivity(intent2);
                                                        break;
                                                    } catch (Exception e52) {
                                                        ug4.g(e52, true);
                                                        dx0Var3.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                dx0Var3.loadUrl(str6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            h2.O = charSequenceArr322;
                            h2.N = onClickListener322;
                            h2.show();
                            dx0Var2.J = h2;
                    }
                }
            });
            return true;
        }
        if (hitTestResult.getType() != 5) {
            return false;
        }
        final String extra2 = hitTestResult.getExtra();
        nm.h3(new Runnable(this) { // from class: nw0
            public final /* synthetic */ pw0 b;

            {
                this.b = this;
            }

            /* JADX WARN: Can't wrap try/catch for region: R(8:22|23|24|(4:28|30|31|32)|37|30|31|32) */
            /* JADX WARN: Code restructure failed: missing block: B:35:0x00ae, code lost:
            
                r4 = e;
             */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                String str;
                String str2;
                Uri parse;
                String str3;
                String str4;
                byte b3 = b2;
                final String str5 = extra2;
                final pw0 pw0Var = this.b;
                final byte b4 = 0;
                final byte b5 = 1;
                switch (b3) {
                    case 0:
                        dx0 dx0Var = pw0Var.a;
                        dz0 h = y69.h(1, null, dx0Var.getContext(), false);
                        try {
                            parse = Uri.parse(str5);
                        } catch (Exception e) {
                            try {
                                ug4.g(e, false);
                            } catch (Exception e2) {
                                e = e2;
                                str = str5;
                                ug4.g(e, true);
                                str2 = str;
                                h.T = true;
                                h.R = str2;
                                h.S = false;
                                CharSequence[] charSequenceArr22 = {fj6.M0(2131747324, null), fj6.M0(2131747326, null), fj6.M0(2131751690, null)};
                                DialogInterface.OnClickListener onClickListener22 = new DialogInterface.OnClickListener() { // from class: ow0
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i) {
                                        byte b6 = b5;
                                        String str6 = str5;
                                        pw0 pw0Var2 = pw0Var;
                                        switch (b6) {
                                            case 0:
                                                dx0 dx0Var22 = pw0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            nm.g(str6);
                                                            hx0 hx0Var = dx0Var22.U;
                                                            if (hx0Var != null) {
                                                                new v41(hx0Var, hx0Var.e).k(false).k(true);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                            if (guessFileName == null) {
                                                                guessFileName = "image.png";
                                                            }
                                                            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                            request.setMimeType("image/*");
                                                            request.setDescription(fj6.M0(2131742239, null));
                                                            request.setNotificationVisibility(1);
                                                            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                            DownloadManager downloadManager = (DownloadManager) dx0Var22.getContext().getSystemService("download");
                                                            if (downloadManager != null) {
                                                                downloadManager.enqueue(request);
                                                            }
                                                            hx0 hx0Var2 = dx0Var22.U;
                                                            if (hx0Var2 != null) {
                                                                new v41(hx0Var2, hx0Var2.e).Q(R.raw.ic_download, 36, nm.X2(fj6.a0(null, null, 2131742238, guessFileName))).k(true);
                                                                break;
                                                            }
                                                        } catch (Exception e32) {
                                                            ug4.g(e32, true);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent.putExtra("create_new_tab", true);
                                                        intent.putExtra("com.android.browser.application_id", dx0Var22.getContext().getPackageName());
                                                        dx0Var22.getContext().startActivity(intent);
                                                        break;
                                                    } catch (Exception e42) {
                                                        ug4.g(e42, true);
                                                        dx0Var22.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                                break;
                                            default:
                                                dx0 dx0Var3 = pw0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            nm.g(str6);
                                                            hx0 hx0Var3 = dx0Var3.U;
                                                            if (hx0Var3 != null) {
                                                                new v41(hx0Var3, hx0Var3.e).k(false).k(true);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                            intent2.putExtra("create_new_tab", true);
                                                            intent2.putExtra("com.android.browser.application_id", dx0Var3.getContext().getPackageName());
                                                            dx0Var3.getContext().startActivity(intent2);
                                                            break;
                                                        } catch (Exception e52) {
                                                            ug4.g(e52, true);
                                                            dx0Var3.loadUrl(str6);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    dx0Var3.loadUrl(str6);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                };
                                h.O = charSequenceArr22;
                                h.N = onClickListener22;
                                h.show();
                                dx0Var.J = h;
                                return;
                            }
                        }
                        if (parse != null && !parse.getScheme().equalsIgnoreCase("data")) {
                            str = f21.x(parse, null, null, f21.a(parse.getHost()), null);
                            str2 = URLDecoder.decode(str.replaceAll("\\+", "%2b"), "UTF-8");
                            h.T = true;
                            h.R = str2;
                            h.S = false;
                            CharSequence[] charSequenceArr222 = {fj6.M0(2131747324, null), fj6.M0(2131747326, null), fj6.M0(2131751690, null)};
                            DialogInterface.OnClickListener onClickListener222 = new DialogInterface.OnClickListener() { // from class: ow0
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i) {
                                    byte b6 = b5;
                                    String str6 = str5;
                                    pw0 pw0Var2 = pw0Var;
                                    switch (b6) {
                                        case 0:
                                            dx0 dx0Var22 = pw0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        nm.g(str6);
                                                        hx0 hx0Var = dx0Var22.U;
                                                        if (hx0Var != null) {
                                                            new v41(hx0Var, hx0Var.e).k(false).k(true);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                        if (guessFileName == null) {
                                                            guessFileName = "image.png";
                                                        }
                                                        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                        request.setMimeType("image/*");
                                                        request.setDescription(fj6.M0(2131742239, null));
                                                        request.setNotificationVisibility(1);
                                                        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                        DownloadManager downloadManager = (DownloadManager) dx0Var22.getContext().getSystemService("download");
                                                        if (downloadManager != null) {
                                                            downloadManager.enqueue(request);
                                                        }
                                                        hx0 hx0Var2 = dx0Var22.U;
                                                        if (hx0Var2 != null) {
                                                            new v41(hx0Var2, hx0Var2.e).Q(R.raw.ic_download, 36, nm.X2(fj6.a0(null, null, 2131742238, guessFileName))).k(true);
                                                            break;
                                                        }
                                                    } catch (Exception e32) {
                                                        ug4.g(e32, true);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                    intent.putExtra("create_new_tab", true);
                                                    intent.putExtra("com.android.browser.application_id", dx0Var22.getContext().getPackageName());
                                                    dx0Var22.getContext().startActivity(intent);
                                                    break;
                                                } catch (Exception e42) {
                                                    ug4.g(e42, true);
                                                    dx0Var22.loadUrl(str6);
                                                    return;
                                                }
                                            }
                                            break;
                                        default:
                                            dx0 dx0Var3 = pw0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        nm.g(str6);
                                                        hx0 hx0Var3 = dx0Var3.U;
                                                        if (hx0Var3 != null) {
                                                            new v41(hx0Var3, hx0Var3.e).k(false).k(true);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent2.putExtra("create_new_tab", true);
                                                        intent2.putExtra("com.android.browser.application_id", dx0Var3.getContext().getPackageName());
                                                        dx0Var3.getContext().startActivity(intent2);
                                                        break;
                                                    } catch (Exception e52) {
                                                        ug4.g(e52, true);
                                                        dx0Var3.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                dx0Var3.loadUrl(str6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            h.O = charSequenceArr222;
                            h.N = onClickListener222;
                            h.show();
                            dx0Var.J = h;
                        }
                        str = str5;
                        str2 = URLDecoder.decode(str.replaceAll("\\+", "%2b"), "UTF-8");
                        h.T = true;
                        h.R = str2;
                        h.S = false;
                        CharSequence[] charSequenceArr2222 = {fj6.M0(2131747324, null), fj6.M0(2131747326, null), fj6.M0(2131751690, null)};
                        DialogInterface.OnClickListener onClickListener2222 = new DialogInterface.OnClickListener() { // from class: ow0
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i) {
                                byte b6 = b5;
                                String str6 = str5;
                                pw0 pw0Var2 = pw0Var;
                                switch (b6) {
                                    case 0:
                                        dx0 dx0Var22 = pw0Var2.a;
                                        if (i != 0) {
                                            if (i != 1) {
                                                if (i == 2) {
                                                    nm.g(str6);
                                                    hx0 hx0Var = dx0Var22.U;
                                                    if (hx0Var != null) {
                                                        new v41(hx0Var, hx0Var.e).k(false).k(true);
                                                        break;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                    if (guessFileName == null) {
                                                        guessFileName = "image.png";
                                                    }
                                                    DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                    request.setMimeType("image/*");
                                                    request.setDescription(fj6.M0(2131742239, null));
                                                    request.setNotificationVisibility(1);
                                                    request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                    DownloadManager downloadManager = (DownloadManager) dx0Var22.getContext().getSystemService("download");
                                                    if (downloadManager != null) {
                                                        downloadManager.enqueue(request);
                                                    }
                                                    hx0 hx0Var2 = dx0Var22.U;
                                                    if (hx0Var2 != null) {
                                                        new v41(hx0Var2, hx0Var2.e).Q(R.raw.ic_download, 36, nm.X2(fj6.a0(null, null, 2131742238, guessFileName))).k(true);
                                                        break;
                                                    }
                                                } catch (Exception e32) {
                                                    ug4.g(e32, true);
                                                    return;
                                                }
                                            }
                                        } else {
                                            try {
                                                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                intent.putExtra("create_new_tab", true);
                                                intent.putExtra("com.android.browser.application_id", dx0Var22.getContext().getPackageName());
                                                dx0Var22.getContext().startActivity(intent);
                                                break;
                                            } catch (Exception e42) {
                                                ug4.g(e42, true);
                                                dx0Var22.loadUrl(str6);
                                                return;
                                            }
                                        }
                                        break;
                                    default:
                                        dx0 dx0Var3 = pw0Var2.a;
                                        if (i != 0) {
                                            if (i != 1) {
                                                if (i == 2) {
                                                    nm.g(str6);
                                                    hx0 hx0Var3 = dx0Var3.U;
                                                    if (hx0Var3 != null) {
                                                        new v41(hx0Var3, hx0Var3.e).k(false).k(true);
                                                        break;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                    intent2.putExtra("create_new_tab", true);
                                                    intent2.putExtra("com.android.browser.application_id", dx0Var3.getContext().getPackageName());
                                                    dx0Var3.getContext().startActivity(intent2);
                                                    break;
                                                } catch (Exception e52) {
                                                    ug4.g(e52, true);
                                                    dx0Var3.loadUrl(str6);
                                                    return;
                                                }
                                            }
                                        } else {
                                            dx0Var3.loadUrl(str6);
                                            break;
                                        }
                                        break;
                                }
                            }
                        };
                        h.O = charSequenceArr2222;
                        h.N = onClickListener2222;
                        h.show();
                        dx0Var.J = h;
                        break;
                    default:
                        dx0 dx0Var2 = pw0Var.a;
                        dz0 h2 = y69.h(1, null, dx0Var2.getContext(), false);
                        try {
                            Uri parse2 = Uri.parse(str5);
                            str3 = f21.x(parse2, null, null, f21.a(parse2.getHost()), null);
                        } catch (Exception e3) {
                            try {
                                ug4.g(e3, false);
                                str3 = str5;
                            } catch (Exception e4) {
                                e = e4;
                                str3 = str5;
                                ug4.g(e, true);
                                str4 = str3;
                                h2.T = true;
                                h2.R = str4;
                                h2.S = false;
                                CharSequence[] charSequenceArr322 = {fj6.M0(2131747326, null), fj6.M0(2131754934, null), fj6.M0(2131751685, null)};
                                DialogInterface.OnClickListener onClickListener322 = new DialogInterface.OnClickListener() { // from class: ow0
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i) {
                                        byte b6 = b4;
                                        String str6 = str5;
                                        pw0 pw0Var2 = pw0Var;
                                        switch (b6) {
                                            case 0:
                                                dx0 dx0Var22 = pw0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            nm.g(str6);
                                                            hx0 hx0Var = dx0Var22.U;
                                                            if (hx0Var != null) {
                                                                new v41(hx0Var, hx0Var.e).k(false).k(true);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                            if (guessFileName == null) {
                                                                guessFileName = "image.png";
                                                            }
                                                            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                            request.setMimeType("image/*");
                                                            request.setDescription(fj6.M0(2131742239, null));
                                                            request.setNotificationVisibility(1);
                                                            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                            DownloadManager downloadManager = (DownloadManager) dx0Var22.getContext().getSystemService("download");
                                                            if (downloadManager != null) {
                                                                downloadManager.enqueue(request);
                                                            }
                                                            hx0 hx0Var2 = dx0Var22.U;
                                                            if (hx0Var2 != null) {
                                                                new v41(hx0Var2, hx0Var2.e).Q(R.raw.ic_download, 36, nm.X2(fj6.a0(null, null, 2131742238, guessFileName))).k(true);
                                                                break;
                                                            }
                                                        } catch (Exception e32) {
                                                            ug4.g(e32, true);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent.putExtra("create_new_tab", true);
                                                        intent.putExtra("com.android.browser.application_id", dx0Var22.getContext().getPackageName());
                                                        dx0Var22.getContext().startActivity(intent);
                                                        break;
                                                    } catch (Exception e42) {
                                                        ug4.g(e42, true);
                                                        dx0Var22.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                                break;
                                            default:
                                                dx0 dx0Var3 = pw0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            nm.g(str6);
                                                            hx0 hx0Var3 = dx0Var3.U;
                                                            if (hx0Var3 != null) {
                                                                new v41(hx0Var3, hx0Var3.e).k(false).k(true);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                            intent2.putExtra("create_new_tab", true);
                                                            intent2.putExtra("com.android.browser.application_id", dx0Var3.getContext().getPackageName());
                                                            dx0Var3.getContext().startActivity(intent2);
                                                            break;
                                                        } catch (Exception e52) {
                                                            ug4.g(e52, true);
                                                            dx0Var3.loadUrl(str6);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    dx0Var3.loadUrl(str6);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                };
                                h2.O = charSequenceArr322;
                                h2.N = onClickListener322;
                                h2.show();
                                dx0Var2.J = h2;
                            }
                        }
                        try {
                            str4 = URLDecoder.decode(str3.replaceAll("\\+", "%2b"), "UTF-8");
                        } catch (Exception e5) {
                            e = e5;
                            ug4.g(e, true);
                            str4 = str3;
                            h2.T = true;
                            h2.R = str4;
                            h2.S = false;
                            CharSequence[] charSequenceArr3222 = {fj6.M0(2131747326, null), fj6.M0(2131754934, null), fj6.M0(2131751685, null)};
                            DialogInterface.OnClickListener onClickListener3222 = new DialogInterface.OnClickListener() { // from class: ow0
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i) {
                                    byte b6 = b4;
                                    String str6 = str5;
                                    pw0 pw0Var2 = pw0Var;
                                    switch (b6) {
                                        case 0:
                                            dx0 dx0Var22 = pw0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        nm.g(str6);
                                                        hx0 hx0Var = dx0Var22.U;
                                                        if (hx0Var != null) {
                                                            new v41(hx0Var, hx0Var.e).k(false).k(true);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                        if (guessFileName == null) {
                                                            guessFileName = "image.png";
                                                        }
                                                        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                        request.setMimeType("image/*");
                                                        request.setDescription(fj6.M0(2131742239, null));
                                                        request.setNotificationVisibility(1);
                                                        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                        DownloadManager downloadManager = (DownloadManager) dx0Var22.getContext().getSystemService("download");
                                                        if (downloadManager != null) {
                                                            downloadManager.enqueue(request);
                                                        }
                                                        hx0 hx0Var2 = dx0Var22.U;
                                                        if (hx0Var2 != null) {
                                                            new v41(hx0Var2, hx0Var2.e).Q(R.raw.ic_download, 36, nm.X2(fj6.a0(null, null, 2131742238, guessFileName))).k(true);
                                                            break;
                                                        }
                                                    } catch (Exception e32) {
                                                        ug4.g(e32, true);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                    intent.putExtra("create_new_tab", true);
                                                    intent.putExtra("com.android.browser.application_id", dx0Var22.getContext().getPackageName());
                                                    dx0Var22.getContext().startActivity(intent);
                                                    break;
                                                } catch (Exception e42) {
                                                    ug4.g(e42, true);
                                                    dx0Var22.loadUrl(str6);
                                                    return;
                                                }
                                            }
                                            break;
                                        default:
                                            dx0 dx0Var3 = pw0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        nm.g(str6);
                                                        hx0 hx0Var3 = dx0Var3.U;
                                                        if (hx0Var3 != null) {
                                                            new v41(hx0Var3, hx0Var3.e).k(false).k(true);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent2.putExtra("create_new_tab", true);
                                                        intent2.putExtra("com.android.browser.application_id", dx0Var3.getContext().getPackageName());
                                                        dx0Var3.getContext().startActivity(intent2);
                                                        break;
                                                    } catch (Exception e52) {
                                                        ug4.g(e52, true);
                                                        dx0Var3.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                dx0Var3.loadUrl(str6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            h2.O = charSequenceArr3222;
                            h2.N = onClickListener3222;
                            h2.show();
                            dx0Var2.J = h2;
                        }
                        h2.T = true;
                        h2.R = str4;
                        h2.S = false;
                        CharSequence[] charSequenceArr32222 = {fj6.M0(2131747326, null), fj6.M0(2131754934, null), fj6.M0(2131751685, null)};
                        DialogInterface.OnClickListener onClickListener32222 = new DialogInterface.OnClickListener() { // from class: ow0
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i) {
                                byte b6 = b4;
                                String str6 = str5;
                                pw0 pw0Var2 = pw0Var;
                                switch (b6) {
                                    case 0:
                                        dx0 dx0Var22 = pw0Var2.a;
                                        if (i != 0) {
                                            if (i != 1) {
                                                if (i == 2) {
                                                    nm.g(str6);
                                                    hx0 hx0Var = dx0Var22.U;
                                                    if (hx0Var != null) {
                                                        new v41(hx0Var, hx0Var.e).k(false).k(true);
                                                        break;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                    if (guessFileName == null) {
                                                        guessFileName = "image.png";
                                                    }
                                                    DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                    request.setMimeType("image/*");
                                                    request.setDescription(fj6.M0(2131742239, null));
                                                    request.setNotificationVisibility(1);
                                                    request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                    DownloadManager downloadManager = (DownloadManager) dx0Var22.getContext().getSystemService("download");
                                                    if (downloadManager != null) {
                                                        downloadManager.enqueue(request);
                                                    }
                                                    hx0 hx0Var2 = dx0Var22.U;
                                                    if (hx0Var2 != null) {
                                                        new v41(hx0Var2, hx0Var2.e).Q(R.raw.ic_download, 36, nm.X2(fj6.a0(null, null, 2131742238, guessFileName))).k(true);
                                                        break;
                                                    }
                                                } catch (Exception e32) {
                                                    ug4.g(e32, true);
                                                    return;
                                                }
                                            }
                                        } else {
                                            try {
                                                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                intent.putExtra("create_new_tab", true);
                                                intent.putExtra("com.android.browser.application_id", dx0Var22.getContext().getPackageName());
                                                dx0Var22.getContext().startActivity(intent);
                                                break;
                                            } catch (Exception e42) {
                                                ug4.g(e42, true);
                                                dx0Var22.loadUrl(str6);
                                                return;
                                            }
                                        }
                                        break;
                                    default:
                                        dx0 dx0Var3 = pw0Var2.a;
                                        if (i != 0) {
                                            if (i != 1) {
                                                if (i == 2) {
                                                    nm.g(str6);
                                                    hx0 hx0Var3 = dx0Var3.U;
                                                    if (hx0Var3 != null) {
                                                        new v41(hx0Var3, hx0Var3.e).k(false).k(true);
                                                        break;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                    intent2.putExtra("create_new_tab", true);
                                                    intent2.putExtra("com.android.browser.application_id", dx0Var3.getContext().getPackageName());
                                                    dx0Var3.getContext().startActivity(intent2);
                                                    break;
                                                } catch (Exception e52) {
                                                    ug4.g(e52, true);
                                                    dx0Var3.loadUrl(str6);
                                                    return;
                                                }
                                            }
                                        } else {
                                            dx0Var3.loadUrl(str6);
                                            break;
                                        }
                                        break;
                                }
                            }
                        };
                        h2.O = charSequenceArr32222;
                        h2.N = onClickListener32222;
                        h2.show();
                        dx0Var2.J = h2;
                }
            }
        });
        return true;
    }
}
