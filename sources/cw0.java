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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class cw0 implements View.OnLongClickListener {
    public final /* synthetic */ qw0 a;

    public cw0(qw0 qw0Var) {
        this.a = qw0Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        WebView.HitTestResult hitTestResult = this.a.getHitTestResult();
        final byte b = 0;
        final byte b2 = 1;
        if (hitTestResult.getType() == 7) {
            final String extra = hitTestResult.getExtra();
            bm.g3(new Runnable(this) { // from class: aw0
                public final /* synthetic */ cw0 b;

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
                    final cw0 cw0Var = this.b;
                    final byte b4 = 0;
                    final byte b5 = 1;
                    switch (b3) {
                        case 0:
                            qw0 qw0Var = cw0Var.a;
                            ry0 g = nu9.g(1, null, qw0Var.getContext(), false);
                            try {
                                parse = Uri.parse(str5);
                            } catch (Exception e) {
                                try {
                                    zf4.g(e, false);
                                } catch (Exception e2) {
                                    e = e2;
                                    str = str5;
                                    zf4.g(e, true);
                                    str2 = str;
                                    g.Q = true;
                                    g.O = str2;
                                    g.P = false;
                                    CharSequence[] charSequenceArr = {wi6.M0(2131747385, null), wi6.M0(2131747387, null), wi6.M0(2131751723, null)};
                                    DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: bw0
                                        @Override // android.content.DialogInterface.OnClickListener
                                        public final void onClick(DialogInterface dialogInterface, int i) {
                                            byte b6 = b5;
                                            String str6 = str5;
                                            cw0 cw0Var2 = cw0Var;
                                            switch (b6) {
                                                case 0:
                                                    qw0 qw0Var2 = cw0Var2.a;
                                                    if (i != 0) {
                                                        if (i != 1) {
                                                            if (i == 2) {
                                                                bm.g(str6);
                                                                vw0 vw0Var = qw0Var2.R;
                                                                if (vw0Var != null) {
                                                                    new j41(vw0Var, vw0Var.e).k(false).k(true);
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
                                                                request.setDescription(wi6.M0(2131742302, null));
                                                                request.setNotificationVisibility(1);
                                                                request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                                DownloadManager downloadManager = (DownloadManager) qw0Var2.getContext().getSystemService("download");
                                                                if (downloadManager != null) {
                                                                    downloadManager.enqueue(request);
                                                                }
                                                                vw0 vw0Var2 = qw0Var2.R;
                                                                if (vw0Var2 != null) {
                                                                    new j41(vw0Var2, vw0Var2.e).Q(R.raw.ic_download, 36, bm.W2(wi6.a0(null, null, 2131742301, guessFileName))).k(true);
                                                                    break;
                                                                }
                                                            } catch (Exception e3) {
                                                                zf4.g(e3, true);
                                                                return;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                            intent.putExtra("create_new_tab", true);
                                                            intent.putExtra("com.android.browser.application_id", qw0Var2.getContext().getPackageName());
                                                            qw0Var2.getContext().startActivity(intent);
                                                            break;
                                                        } catch (Exception e4) {
                                                            zf4.g(e4, true);
                                                            qw0Var2.loadUrl(str6);
                                                            return;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    qw0 qw0Var3 = cw0Var2.a;
                                                    if (i != 0) {
                                                        if (i != 1) {
                                                            if (i == 2) {
                                                                bm.g(str6);
                                                                vw0 vw0Var3 = qw0Var3.R;
                                                                if (vw0Var3 != null) {
                                                                    new j41(vw0Var3, vw0Var3.e).k(false).k(true);
                                                                    break;
                                                                }
                                                            }
                                                        } else {
                                                            try {
                                                                Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                                intent2.putExtra("create_new_tab", true);
                                                                intent2.putExtra("com.android.browser.application_id", qw0Var3.getContext().getPackageName());
                                                                qw0Var3.getContext().startActivity(intent2);
                                                                break;
                                                            } catch (Exception e5) {
                                                                zf4.g(e5, true);
                                                                qw0Var3.loadUrl(str6);
                                                                return;
                                                            }
                                                        }
                                                    } else {
                                                        qw0Var3.loadUrl(str6);
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    };
                                    g.L = charSequenceArr;
                                    g.K = onClickListener;
                                    g.show();
                                    qw0Var.G = g;
                                    return;
                                }
                            }
                            if (parse != null && !parse.getScheme().equalsIgnoreCase("data")) {
                                str = s11.x(parse, null, null, s11.a(parse.getHost()), null);
                                str2 = URLDecoder.decode(str.replaceAll("\\+", "%2b"), "UTF-8");
                                g.Q = true;
                                g.O = str2;
                                g.P = false;
                                CharSequence[] charSequenceArr2 = {wi6.M0(2131747385, null), wi6.M0(2131747387, null), wi6.M0(2131751723, null)};
                                DialogInterface.OnClickListener onClickListener2 = new DialogInterface.OnClickListener() { // from class: bw0
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i) {
                                        byte b6 = b5;
                                        String str6 = str5;
                                        cw0 cw0Var2 = cw0Var;
                                        switch (b6) {
                                            case 0:
                                                qw0 qw0Var2 = cw0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            bm.g(str6);
                                                            vw0 vw0Var = qw0Var2.R;
                                                            if (vw0Var != null) {
                                                                new j41(vw0Var, vw0Var.e).k(false).k(true);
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
                                                            request.setDescription(wi6.M0(2131742302, null));
                                                            request.setNotificationVisibility(1);
                                                            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                            DownloadManager downloadManager = (DownloadManager) qw0Var2.getContext().getSystemService("download");
                                                            if (downloadManager != null) {
                                                                downloadManager.enqueue(request);
                                                            }
                                                            vw0 vw0Var2 = qw0Var2.R;
                                                            if (vw0Var2 != null) {
                                                                new j41(vw0Var2, vw0Var2.e).Q(R.raw.ic_download, 36, bm.W2(wi6.a0(null, null, 2131742301, guessFileName))).k(true);
                                                                break;
                                                            }
                                                        } catch (Exception e3) {
                                                            zf4.g(e3, true);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent.putExtra("create_new_tab", true);
                                                        intent.putExtra("com.android.browser.application_id", qw0Var2.getContext().getPackageName());
                                                        qw0Var2.getContext().startActivity(intent);
                                                        break;
                                                    } catch (Exception e4) {
                                                        zf4.g(e4, true);
                                                        qw0Var2.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                                break;
                                            default:
                                                qw0 qw0Var3 = cw0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            bm.g(str6);
                                                            vw0 vw0Var3 = qw0Var3.R;
                                                            if (vw0Var3 != null) {
                                                                new j41(vw0Var3, vw0Var3.e).k(false).k(true);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                            intent2.putExtra("create_new_tab", true);
                                                            intent2.putExtra("com.android.browser.application_id", qw0Var3.getContext().getPackageName());
                                                            qw0Var3.getContext().startActivity(intent2);
                                                            break;
                                                        } catch (Exception e5) {
                                                            zf4.g(e5, true);
                                                            qw0Var3.loadUrl(str6);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    qw0Var3.loadUrl(str6);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                };
                                g.L = charSequenceArr2;
                                g.K = onClickListener2;
                                g.show();
                                qw0Var.G = g;
                            }
                            str = str5;
                            str2 = URLDecoder.decode(str.replaceAll("\\+", "%2b"), "UTF-8");
                            g.Q = true;
                            g.O = str2;
                            g.P = false;
                            CharSequence[] charSequenceArr22 = {wi6.M0(2131747385, null), wi6.M0(2131747387, null), wi6.M0(2131751723, null)};
                            DialogInterface.OnClickListener onClickListener22 = new DialogInterface.OnClickListener() { // from class: bw0
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i) {
                                    byte b6 = b5;
                                    String str6 = str5;
                                    cw0 cw0Var2 = cw0Var;
                                    switch (b6) {
                                        case 0:
                                            qw0 qw0Var2 = cw0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        bm.g(str6);
                                                        vw0 vw0Var = qw0Var2.R;
                                                        if (vw0Var != null) {
                                                            new j41(vw0Var, vw0Var.e).k(false).k(true);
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
                                                        request.setDescription(wi6.M0(2131742302, null));
                                                        request.setNotificationVisibility(1);
                                                        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                        DownloadManager downloadManager = (DownloadManager) qw0Var2.getContext().getSystemService("download");
                                                        if (downloadManager != null) {
                                                            downloadManager.enqueue(request);
                                                        }
                                                        vw0 vw0Var2 = qw0Var2.R;
                                                        if (vw0Var2 != null) {
                                                            new j41(vw0Var2, vw0Var2.e).Q(R.raw.ic_download, 36, bm.W2(wi6.a0(null, null, 2131742301, guessFileName))).k(true);
                                                            break;
                                                        }
                                                    } catch (Exception e3) {
                                                        zf4.g(e3, true);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                    intent.putExtra("create_new_tab", true);
                                                    intent.putExtra("com.android.browser.application_id", qw0Var2.getContext().getPackageName());
                                                    qw0Var2.getContext().startActivity(intent);
                                                    break;
                                                } catch (Exception e4) {
                                                    zf4.g(e4, true);
                                                    qw0Var2.loadUrl(str6);
                                                    return;
                                                }
                                            }
                                            break;
                                        default:
                                            qw0 qw0Var3 = cw0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        bm.g(str6);
                                                        vw0 vw0Var3 = qw0Var3.R;
                                                        if (vw0Var3 != null) {
                                                            new j41(vw0Var3, vw0Var3.e).k(false).k(true);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent2.putExtra("create_new_tab", true);
                                                        intent2.putExtra("com.android.browser.application_id", qw0Var3.getContext().getPackageName());
                                                        qw0Var3.getContext().startActivity(intent2);
                                                        break;
                                                    } catch (Exception e5) {
                                                        zf4.g(e5, true);
                                                        qw0Var3.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                qw0Var3.loadUrl(str6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            g.L = charSequenceArr22;
                            g.K = onClickListener22;
                            g.show();
                            qw0Var.G = g;
                            break;
                        default:
                            qw0 qw0Var2 = cw0Var.a;
                            ry0 g2 = nu9.g(1, null, qw0Var2.getContext(), false);
                            try {
                                Uri parse2 = Uri.parse(str5);
                                str3 = s11.x(parse2, null, null, s11.a(parse2.getHost()), null);
                            } catch (Exception e3) {
                                try {
                                    zf4.g(e3, false);
                                    str3 = str5;
                                } catch (Exception e4) {
                                    e = e4;
                                    str3 = str5;
                                    zf4.g(e, true);
                                    str4 = str3;
                                    g2.Q = true;
                                    g2.O = str4;
                                    g2.P = false;
                                    CharSequence[] charSequenceArr3 = {wi6.M0(2131747387, null), wi6.M0(2131754934, null), wi6.M0(2131751718, null)};
                                    DialogInterface.OnClickListener onClickListener3 = new DialogInterface.OnClickListener() { // from class: bw0
                                        @Override // android.content.DialogInterface.OnClickListener
                                        public final void onClick(DialogInterface dialogInterface, int i) {
                                            byte b6 = b4;
                                            String str6 = str5;
                                            cw0 cw0Var2 = cw0Var;
                                            switch (b6) {
                                                case 0:
                                                    qw0 qw0Var22 = cw0Var2.a;
                                                    if (i != 0) {
                                                        if (i != 1) {
                                                            if (i == 2) {
                                                                bm.g(str6);
                                                                vw0 vw0Var = qw0Var22.R;
                                                                if (vw0Var != null) {
                                                                    new j41(vw0Var, vw0Var.e).k(false).k(true);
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
                                                                request.setDescription(wi6.M0(2131742302, null));
                                                                request.setNotificationVisibility(1);
                                                                request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                                DownloadManager downloadManager = (DownloadManager) qw0Var22.getContext().getSystemService("download");
                                                                if (downloadManager != null) {
                                                                    downloadManager.enqueue(request);
                                                                }
                                                                vw0 vw0Var2 = qw0Var22.R;
                                                                if (vw0Var2 != null) {
                                                                    new j41(vw0Var2, vw0Var2.e).Q(R.raw.ic_download, 36, bm.W2(wi6.a0(null, null, 2131742301, guessFileName))).k(true);
                                                                    break;
                                                                }
                                                            } catch (Exception e32) {
                                                                zf4.g(e32, true);
                                                                return;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                            intent.putExtra("create_new_tab", true);
                                                            intent.putExtra("com.android.browser.application_id", qw0Var22.getContext().getPackageName());
                                                            qw0Var22.getContext().startActivity(intent);
                                                            break;
                                                        } catch (Exception e42) {
                                                            zf4.g(e42, true);
                                                            qw0Var22.loadUrl(str6);
                                                            return;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    qw0 qw0Var3 = cw0Var2.a;
                                                    if (i != 0) {
                                                        if (i != 1) {
                                                            if (i == 2) {
                                                                bm.g(str6);
                                                                vw0 vw0Var3 = qw0Var3.R;
                                                                if (vw0Var3 != null) {
                                                                    new j41(vw0Var3, vw0Var3.e).k(false).k(true);
                                                                    break;
                                                                }
                                                            }
                                                        } else {
                                                            try {
                                                                Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                                intent2.putExtra("create_new_tab", true);
                                                                intent2.putExtra("com.android.browser.application_id", qw0Var3.getContext().getPackageName());
                                                                qw0Var3.getContext().startActivity(intent2);
                                                                break;
                                                            } catch (Exception e5) {
                                                                zf4.g(e5, true);
                                                                qw0Var3.loadUrl(str6);
                                                                return;
                                                            }
                                                        }
                                                    } else {
                                                        qw0Var3.loadUrl(str6);
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    };
                                    g2.L = charSequenceArr3;
                                    g2.K = onClickListener3;
                                    g2.show();
                                    qw0Var2.G = g2;
                                }
                            }
                            try {
                                str4 = URLDecoder.decode(str3.replaceAll("\\+", "%2b"), "UTF-8");
                            } catch (Exception e5) {
                                e = e5;
                                zf4.g(e, true);
                                str4 = str3;
                                g2.Q = true;
                                g2.O = str4;
                                g2.P = false;
                                CharSequence[] charSequenceArr32 = {wi6.M0(2131747387, null), wi6.M0(2131754934, null), wi6.M0(2131751718, null)};
                                DialogInterface.OnClickListener onClickListener32 = new DialogInterface.OnClickListener() { // from class: bw0
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i) {
                                        byte b6 = b4;
                                        String str6 = str5;
                                        cw0 cw0Var2 = cw0Var;
                                        switch (b6) {
                                            case 0:
                                                qw0 qw0Var22 = cw0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            bm.g(str6);
                                                            vw0 vw0Var = qw0Var22.R;
                                                            if (vw0Var != null) {
                                                                new j41(vw0Var, vw0Var.e).k(false).k(true);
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
                                                            request.setDescription(wi6.M0(2131742302, null));
                                                            request.setNotificationVisibility(1);
                                                            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                            DownloadManager downloadManager = (DownloadManager) qw0Var22.getContext().getSystemService("download");
                                                            if (downloadManager != null) {
                                                                downloadManager.enqueue(request);
                                                            }
                                                            vw0 vw0Var2 = qw0Var22.R;
                                                            if (vw0Var2 != null) {
                                                                new j41(vw0Var2, vw0Var2.e).Q(R.raw.ic_download, 36, bm.W2(wi6.a0(null, null, 2131742301, guessFileName))).k(true);
                                                                break;
                                                            }
                                                        } catch (Exception e32) {
                                                            zf4.g(e32, true);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent.putExtra("create_new_tab", true);
                                                        intent.putExtra("com.android.browser.application_id", qw0Var22.getContext().getPackageName());
                                                        qw0Var22.getContext().startActivity(intent);
                                                        break;
                                                    } catch (Exception e42) {
                                                        zf4.g(e42, true);
                                                        qw0Var22.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                                break;
                                            default:
                                                qw0 qw0Var3 = cw0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            bm.g(str6);
                                                            vw0 vw0Var3 = qw0Var3.R;
                                                            if (vw0Var3 != null) {
                                                                new j41(vw0Var3, vw0Var3.e).k(false).k(true);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                            intent2.putExtra("create_new_tab", true);
                                                            intent2.putExtra("com.android.browser.application_id", qw0Var3.getContext().getPackageName());
                                                            qw0Var3.getContext().startActivity(intent2);
                                                            break;
                                                        } catch (Exception e52) {
                                                            zf4.g(e52, true);
                                                            qw0Var3.loadUrl(str6);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    qw0Var3.loadUrl(str6);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                };
                                g2.L = charSequenceArr32;
                                g2.K = onClickListener32;
                                g2.show();
                                qw0Var2.G = g2;
                            }
                            g2.Q = true;
                            g2.O = str4;
                            g2.P = false;
                            CharSequence[] charSequenceArr322 = {wi6.M0(2131747387, null), wi6.M0(2131754934, null), wi6.M0(2131751718, null)};
                            DialogInterface.OnClickListener onClickListener322 = new DialogInterface.OnClickListener() { // from class: bw0
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i) {
                                    byte b6 = b4;
                                    String str6 = str5;
                                    cw0 cw0Var2 = cw0Var;
                                    switch (b6) {
                                        case 0:
                                            qw0 qw0Var22 = cw0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        bm.g(str6);
                                                        vw0 vw0Var = qw0Var22.R;
                                                        if (vw0Var != null) {
                                                            new j41(vw0Var, vw0Var.e).k(false).k(true);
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
                                                        request.setDescription(wi6.M0(2131742302, null));
                                                        request.setNotificationVisibility(1);
                                                        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                        DownloadManager downloadManager = (DownloadManager) qw0Var22.getContext().getSystemService("download");
                                                        if (downloadManager != null) {
                                                            downloadManager.enqueue(request);
                                                        }
                                                        vw0 vw0Var2 = qw0Var22.R;
                                                        if (vw0Var2 != null) {
                                                            new j41(vw0Var2, vw0Var2.e).Q(R.raw.ic_download, 36, bm.W2(wi6.a0(null, null, 2131742301, guessFileName))).k(true);
                                                            break;
                                                        }
                                                    } catch (Exception e32) {
                                                        zf4.g(e32, true);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                    intent.putExtra("create_new_tab", true);
                                                    intent.putExtra("com.android.browser.application_id", qw0Var22.getContext().getPackageName());
                                                    qw0Var22.getContext().startActivity(intent);
                                                    break;
                                                } catch (Exception e42) {
                                                    zf4.g(e42, true);
                                                    qw0Var22.loadUrl(str6);
                                                    return;
                                                }
                                            }
                                            break;
                                        default:
                                            qw0 qw0Var3 = cw0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        bm.g(str6);
                                                        vw0 vw0Var3 = qw0Var3.R;
                                                        if (vw0Var3 != null) {
                                                            new j41(vw0Var3, vw0Var3.e).k(false).k(true);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent2.putExtra("create_new_tab", true);
                                                        intent2.putExtra("com.android.browser.application_id", qw0Var3.getContext().getPackageName());
                                                        qw0Var3.getContext().startActivity(intent2);
                                                        break;
                                                    } catch (Exception e52) {
                                                        zf4.g(e52, true);
                                                        qw0Var3.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                qw0Var3.loadUrl(str6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            g2.L = charSequenceArr322;
                            g2.K = onClickListener322;
                            g2.show();
                            qw0Var2.G = g2;
                    }
                }
            });
            return true;
        }
        if (hitTestResult.getType() != 5) {
            return false;
        }
        final String extra2 = hitTestResult.getExtra();
        bm.g3(new Runnable(this) { // from class: aw0
            public final /* synthetic */ cw0 b;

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
                final cw0 cw0Var = this.b;
                final byte b4 = 0;
                final byte b5 = 1;
                switch (b3) {
                    case 0:
                        qw0 qw0Var = cw0Var.a;
                        ry0 g = nu9.g(1, null, qw0Var.getContext(), false);
                        try {
                            parse = Uri.parse(str5);
                        } catch (Exception e) {
                            try {
                                zf4.g(e, false);
                            } catch (Exception e2) {
                                e = e2;
                                str = str5;
                                zf4.g(e, true);
                                str2 = str;
                                g.Q = true;
                                g.O = str2;
                                g.P = false;
                                CharSequence[] charSequenceArr22 = {wi6.M0(2131747385, null), wi6.M0(2131747387, null), wi6.M0(2131751723, null)};
                                DialogInterface.OnClickListener onClickListener22 = new DialogInterface.OnClickListener() { // from class: bw0
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i) {
                                        byte b6 = b5;
                                        String str6 = str5;
                                        cw0 cw0Var2 = cw0Var;
                                        switch (b6) {
                                            case 0:
                                                qw0 qw0Var22 = cw0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            bm.g(str6);
                                                            vw0 vw0Var = qw0Var22.R;
                                                            if (vw0Var != null) {
                                                                new j41(vw0Var, vw0Var.e).k(false).k(true);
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
                                                            request.setDescription(wi6.M0(2131742302, null));
                                                            request.setNotificationVisibility(1);
                                                            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                            DownloadManager downloadManager = (DownloadManager) qw0Var22.getContext().getSystemService("download");
                                                            if (downloadManager != null) {
                                                                downloadManager.enqueue(request);
                                                            }
                                                            vw0 vw0Var2 = qw0Var22.R;
                                                            if (vw0Var2 != null) {
                                                                new j41(vw0Var2, vw0Var2.e).Q(R.raw.ic_download, 36, bm.W2(wi6.a0(null, null, 2131742301, guessFileName))).k(true);
                                                                break;
                                                            }
                                                        } catch (Exception e32) {
                                                            zf4.g(e32, true);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent.putExtra("create_new_tab", true);
                                                        intent.putExtra("com.android.browser.application_id", qw0Var22.getContext().getPackageName());
                                                        qw0Var22.getContext().startActivity(intent);
                                                        break;
                                                    } catch (Exception e42) {
                                                        zf4.g(e42, true);
                                                        qw0Var22.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                                break;
                                            default:
                                                qw0 qw0Var3 = cw0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            bm.g(str6);
                                                            vw0 vw0Var3 = qw0Var3.R;
                                                            if (vw0Var3 != null) {
                                                                new j41(vw0Var3, vw0Var3.e).k(false).k(true);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                            intent2.putExtra("create_new_tab", true);
                                                            intent2.putExtra("com.android.browser.application_id", qw0Var3.getContext().getPackageName());
                                                            qw0Var3.getContext().startActivity(intent2);
                                                            break;
                                                        } catch (Exception e52) {
                                                            zf4.g(e52, true);
                                                            qw0Var3.loadUrl(str6);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    qw0Var3.loadUrl(str6);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                };
                                g.L = charSequenceArr22;
                                g.K = onClickListener22;
                                g.show();
                                qw0Var.G = g;
                                return;
                            }
                        }
                        if (parse != null && !parse.getScheme().equalsIgnoreCase("data")) {
                            str = s11.x(parse, null, null, s11.a(parse.getHost()), null);
                            str2 = URLDecoder.decode(str.replaceAll("\\+", "%2b"), "UTF-8");
                            g.Q = true;
                            g.O = str2;
                            g.P = false;
                            CharSequence[] charSequenceArr222 = {wi6.M0(2131747385, null), wi6.M0(2131747387, null), wi6.M0(2131751723, null)};
                            DialogInterface.OnClickListener onClickListener222 = new DialogInterface.OnClickListener() { // from class: bw0
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i) {
                                    byte b6 = b5;
                                    String str6 = str5;
                                    cw0 cw0Var2 = cw0Var;
                                    switch (b6) {
                                        case 0:
                                            qw0 qw0Var22 = cw0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        bm.g(str6);
                                                        vw0 vw0Var = qw0Var22.R;
                                                        if (vw0Var != null) {
                                                            new j41(vw0Var, vw0Var.e).k(false).k(true);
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
                                                        request.setDescription(wi6.M0(2131742302, null));
                                                        request.setNotificationVisibility(1);
                                                        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                        DownloadManager downloadManager = (DownloadManager) qw0Var22.getContext().getSystemService("download");
                                                        if (downloadManager != null) {
                                                            downloadManager.enqueue(request);
                                                        }
                                                        vw0 vw0Var2 = qw0Var22.R;
                                                        if (vw0Var2 != null) {
                                                            new j41(vw0Var2, vw0Var2.e).Q(R.raw.ic_download, 36, bm.W2(wi6.a0(null, null, 2131742301, guessFileName))).k(true);
                                                            break;
                                                        }
                                                    } catch (Exception e32) {
                                                        zf4.g(e32, true);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                    intent.putExtra("create_new_tab", true);
                                                    intent.putExtra("com.android.browser.application_id", qw0Var22.getContext().getPackageName());
                                                    qw0Var22.getContext().startActivity(intent);
                                                    break;
                                                } catch (Exception e42) {
                                                    zf4.g(e42, true);
                                                    qw0Var22.loadUrl(str6);
                                                    return;
                                                }
                                            }
                                            break;
                                        default:
                                            qw0 qw0Var3 = cw0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        bm.g(str6);
                                                        vw0 vw0Var3 = qw0Var3.R;
                                                        if (vw0Var3 != null) {
                                                            new j41(vw0Var3, vw0Var3.e).k(false).k(true);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent2.putExtra("create_new_tab", true);
                                                        intent2.putExtra("com.android.browser.application_id", qw0Var3.getContext().getPackageName());
                                                        qw0Var3.getContext().startActivity(intent2);
                                                        break;
                                                    } catch (Exception e52) {
                                                        zf4.g(e52, true);
                                                        qw0Var3.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                qw0Var3.loadUrl(str6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            g.L = charSequenceArr222;
                            g.K = onClickListener222;
                            g.show();
                            qw0Var.G = g;
                        }
                        str = str5;
                        str2 = URLDecoder.decode(str.replaceAll("\\+", "%2b"), "UTF-8");
                        g.Q = true;
                        g.O = str2;
                        g.P = false;
                        CharSequence[] charSequenceArr2222 = {wi6.M0(2131747385, null), wi6.M0(2131747387, null), wi6.M0(2131751723, null)};
                        DialogInterface.OnClickListener onClickListener2222 = new DialogInterface.OnClickListener() { // from class: bw0
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i) {
                                byte b6 = b5;
                                String str6 = str5;
                                cw0 cw0Var2 = cw0Var;
                                switch (b6) {
                                    case 0:
                                        qw0 qw0Var22 = cw0Var2.a;
                                        if (i != 0) {
                                            if (i != 1) {
                                                if (i == 2) {
                                                    bm.g(str6);
                                                    vw0 vw0Var = qw0Var22.R;
                                                    if (vw0Var != null) {
                                                        new j41(vw0Var, vw0Var.e).k(false).k(true);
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
                                                    request.setDescription(wi6.M0(2131742302, null));
                                                    request.setNotificationVisibility(1);
                                                    request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                    DownloadManager downloadManager = (DownloadManager) qw0Var22.getContext().getSystemService("download");
                                                    if (downloadManager != null) {
                                                        downloadManager.enqueue(request);
                                                    }
                                                    vw0 vw0Var2 = qw0Var22.R;
                                                    if (vw0Var2 != null) {
                                                        new j41(vw0Var2, vw0Var2.e).Q(R.raw.ic_download, 36, bm.W2(wi6.a0(null, null, 2131742301, guessFileName))).k(true);
                                                        break;
                                                    }
                                                } catch (Exception e32) {
                                                    zf4.g(e32, true);
                                                    return;
                                                }
                                            }
                                        } else {
                                            try {
                                                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                intent.putExtra("create_new_tab", true);
                                                intent.putExtra("com.android.browser.application_id", qw0Var22.getContext().getPackageName());
                                                qw0Var22.getContext().startActivity(intent);
                                                break;
                                            } catch (Exception e42) {
                                                zf4.g(e42, true);
                                                qw0Var22.loadUrl(str6);
                                                return;
                                            }
                                        }
                                        break;
                                    default:
                                        qw0 qw0Var3 = cw0Var2.a;
                                        if (i != 0) {
                                            if (i != 1) {
                                                if (i == 2) {
                                                    bm.g(str6);
                                                    vw0 vw0Var3 = qw0Var3.R;
                                                    if (vw0Var3 != null) {
                                                        new j41(vw0Var3, vw0Var3.e).k(false).k(true);
                                                        break;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                    intent2.putExtra("create_new_tab", true);
                                                    intent2.putExtra("com.android.browser.application_id", qw0Var3.getContext().getPackageName());
                                                    qw0Var3.getContext().startActivity(intent2);
                                                    break;
                                                } catch (Exception e52) {
                                                    zf4.g(e52, true);
                                                    qw0Var3.loadUrl(str6);
                                                    return;
                                                }
                                            }
                                        } else {
                                            qw0Var3.loadUrl(str6);
                                            break;
                                        }
                                        break;
                                }
                            }
                        };
                        g.L = charSequenceArr2222;
                        g.K = onClickListener2222;
                        g.show();
                        qw0Var.G = g;
                        break;
                    default:
                        qw0 qw0Var2 = cw0Var.a;
                        ry0 g2 = nu9.g(1, null, qw0Var2.getContext(), false);
                        try {
                            Uri parse2 = Uri.parse(str5);
                            str3 = s11.x(parse2, null, null, s11.a(parse2.getHost()), null);
                        } catch (Exception e3) {
                            try {
                                zf4.g(e3, false);
                                str3 = str5;
                            } catch (Exception e4) {
                                e = e4;
                                str3 = str5;
                                zf4.g(e, true);
                                str4 = str3;
                                g2.Q = true;
                                g2.O = str4;
                                g2.P = false;
                                CharSequence[] charSequenceArr322 = {wi6.M0(2131747387, null), wi6.M0(2131754934, null), wi6.M0(2131751718, null)};
                                DialogInterface.OnClickListener onClickListener322 = new DialogInterface.OnClickListener() { // from class: bw0
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i) {
                                        byte b6 = b4;
                                        String str6 = str5;
                                        cw0 cw0Var2 = cw0Var;
                                        switch (b6) {
                                            case 0:
                                                qw0 qw0Var22 = cw0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            bm.g(str6);
                                                            vw0 vw0Var = qw0Var22.R;
                                                            if (vw0Var != null) {
                                                                new j41(vw0Var, vw0Var.e).k(false).k(true);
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
                                                            request.setDescription(wi6.M0(2131742302, null));
                                                            request.setNotificationVisibility(1);
                                                            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                            DownloadManager downloadManager = (DownloadManager) qw0Var22.getContext().getSystemService("download");
                                                            if (downloadManager != null) {
                                                                downloadManager.enqueue(request);
                                                            }
                                                            vw0 vw0Var2 = qw0Var22.R;
                                                            if (vw0Var2 != null) {
                                                                new j41(vw0Var2, vw0Var2.e).Q(R.raw.ic_download, 36, bm.W2(wi6.a0(null, null, 2131742301, guessFileName))).k(true);
                                                                break;
                                                            }
                                                        } catch (Exception e32) {
                                                            zf4.g(e32, true);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent.putExtra("create_new_tab", true);
                                                        intent.putExtra("com.android.browser.application_id", qw0Var22.getContext().getPackageName());
                                                        qw0Var22.getContext().startActivity(intent);
                                                        break;
                                                    } catch (Exception e42) {
                                                        zf4.g(e42, true);
                                                        qw0Var22.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                                break;
                                            default:
                                                qw0 qw0Var3 = cw0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            bm.g(str6);
                                                            vw0 vw0Var3 = qw0Var3.R;
                                                            if (vw0Var3 != null) {
                                                                new j41(vw0Var3, vw0Var3.e).k(false).k(true);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                            intent2.putExtra("create_new_tab", true);
                                                            intent2.putExtra("com.android.browser.application_id", qw0Var3.getContext().getPackageName());
                                                            qw0Var3.getContext().startActivity(intent2);
                                                            break;
                                                        } catch (Exception e52) {
                                                            zf4.g(e52, true);
                                                            qw0Var3.loadUrl(str6);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    qw0Var3.loadUrl(str6);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                };
                                g2.L = charSequenceArr322;
                                g2.K = onClickListener322;
                                g2.show();
                                qw0Var2.G = g2;
                            }
                        }
                        try {
                            str4 = URLDecoder.decode(str3.replaceAll("\\+", "%2b"), "UTF-8");
                        } catch (Exception e5) {
                            e = e5;
                            zf4.g(e, true);
                            str4 = str3;
                            g2.Q = true;
                            g2.O = str4;
                            g2.P = false;
                            CharSequence[] charSequenceArr3222 = {wi6.M0(2131747387, null), wi6.M0(2131754934, null), wi6.M0(2131751718, null)};
                            DialogInterface.OnClickListener onClickListener3222 = new DialogInterface.OnClickListener() { // from class: bw0
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i) {
                                    byte b6 = b4;
                                    String str6 = str5;
                                    cw0 cw0Var2 = cw0Var;
                                    switch (b6) {
                                        case 0:
                                            qw0 qw0Var22 = cw0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        bm.g(str6);
                                                        vw0 vw0Var = qw0Var22.R;
                                                        if (vw0Var != null) {
                                                            new j41(vw0Var, vw0Var.e).k(false).k(true);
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
                                                        request.setDescription(wi6.M0(2131742302, null));
                                                        request.setNotificationVisibility(1);
                                                        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                        DownloadManager downloadManager = (DownloadManager) qw0Var22.getContext().getSystemService("download");
                                                        if (downloadManager != null) {
                                                            downloadManager.enqueue(request);
                                                        }
                                                        vw0 vw0Var2 = qw0Var22.R;
                                                        if (vw0Var2 != null) {
                                                            new j41(vw0Var2, vw0Var2.e).Q(R.raw.ic_download, 36, bm.W2(wi6.a0(null, null, 2131742301, guessFileName))).k(true);
                                                            break;
                                                        }
                                                    } catch (Exception e32) {
                                                        zf4.g(e32, true);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                    intent.putExtra("create_new_tab", true);
                                                    intent.putExtra("com.android.browser.application_id", qw0Var22.getContext().getPackageName());
                                                    qw0Var22.getContext().startActivity(intent);
                                                    break;
                                                } catch (Exception e42) {
                                                    zf4.g(e42, true);
                                                    qw0Var22.loadUrl(str6);
                                                    return;
                                                }
                                            }
                                            break;
                                        default:
                                            qw0 qw0Var3 = cw0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        bm.g(str6);
                                                        vw0 vw0Var3 = qw0Var3.R;
                                                        if (vw0Var3 != null) {
                                                            new j41(vw0Var3, vw0Var3.e).k(false).k(true);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent2.putExtra("create_new_tab", true);
                                                        intent2.putExtra("com.android.browser.application_id", qw0Var3.getContext().getPackageName());
                                                        qw0Var3.getContext().startActivity(intent2);
                                                        break;
                                                    } catch (Exception e52) {
                                                        zf4.g(e52, true);
                                                        qw0Var3.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                qw0Var3.loadUrl(str6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            g2.L = charSequenceArr3222;
                            g2.K = onClickListener3222;
                            g2.show();
                            qw0Var2.G = g2;
                        }
                        g2.Q = true;
                        g2.O = str4;
                        g2.P = false;
                        CharSequence[] charSequenceArr32222 = {wi6.M0(2131747387, null), wi6.M0(2131754934, null), wi6.M0(2131751718, null)};
                        DialogInterface.OnClickListener onClickListener32222 = new DialogInterface.OnClickListener() { // from class: bw0
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i) {
                                byte b6 = b4;
                                String str6 = str5;
                                cw0 cw0Var2 = cw0Var;
                                switch (b6) {
                                    case 0:
                                        qw0 qw0Var22 = cw0Var2.a;
                                        if (i != 0) {
                                            if (i != 1) {
                                                if (i == 2) {
                                                    bm.g(str6);
                                                    vw0 vw0Var = qw0Var22.R;
                                                    if (vw0Var != null) {
                                                        new j41(vw0Var, vw0Var.e).k(false).k(true);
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
                                                    request.setDescription(wi6.M0(2131742302, null));
                                                    request.setNotificationVisibility(1);
                                                    request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                    DownloadManager downloadManager = (DownloadManager) qw0Var22.getContext().getSystemService("download");
                                                    if (downloadManager != null) {
                                                        downloadManager.enqueue(request);
                                                    }
                                                    vw0 vw0Var2 = qw0Var22.R;
                                                    if (vw0Var2 != null) {
                                                        new j41(vw0Var2, vw0Var2.e).Q(R.raw.ic_download, 36, bm.W2(wi6.a0(null, null, 2131742301, guessFileName))).k(true);
                                                        break;
                                                    }
                                                } catch (Exception e32) {
                                                    zf4.g(e32, true);
                                                    return;
                                                }
                                            }
                                        } else {
                                            try {
                                                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                intent.putExtra("create_new_tab", true);
                                                intent.putExtra("com.android.browser.application_id", qw0Var22.getContext().getPackageName());
                                                qw0Var22.getContext().startActivity(intent);
                                                break;
                                            } catch (Exception e42) {
                                                zf4.g(e42, true);
                                                qw0Var22.loadUrl(str6);
                                                return;
                                            }
                                        }
                                        break;
                                    default:
                                        qw0 qw0Var3 = cw0Var2.a;
                                        if (i != 0) {
                                            if (i != 1) {
                                                if (i == 2) {
                                                    bm.g(str6);
                                                    vw0 vw0Var3 = qw0Var3.R;
                                                    if (vw0Var3 != null) {
                                                        new j41(vw0Var3, vw0Var3.e).k(false).k(true);
                                                        break;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                    intent2.putExtra("create_new_tab", true);
                                                    intent2.putExtra("com.android.browser.application_id", qw0Var3.getContext().getPackageName());
                                                    qw0Var3.getContext().startActivity(intent2);
                                                    break;
                                                } catch (Exception e52) {
                                                    zf4.g(e52, true);
                                                    qw0Var3.loadUrl(str6);
                                                    return;
                                                }
                                            }
                                        } else {
                                            qw0Var3.loadUrl(str6);
                                            break;
                                        }
                                        break;
                                }
                            }
                        };
                        g2.L = charSequenceArr32222;
                        g2.K = onClickListener32222;
                        g2.show();
                        qw0Var2.G = g2;
                }
            }
        });
        return true;
    }
}
