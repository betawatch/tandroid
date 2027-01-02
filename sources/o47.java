// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class o47 extends TLObject {
    public final /* synthetic */ byte a = 0;
    public int b;
    public final TLObject c;

    public o47(a9c a9cVar) {
        this.b = 0;
        this.c = a9cVar;
        int i = a9cVar.voiceTranscription != null ? 1 : 0;
        this.b = i;
        int i2 = i | (a9cVar.voiceTranscriptionForce ? 2 : 0);
        this.b = i2;
        int i3 = i2 | (a9cVar.originalLanguage != null ? 4 : 0);
        this.b = i3;
        int i4 = i3 | (a9cVar.translatedToLanguage != null ? 8 : 0);
        this.b = i4;
        int i5 = i4 | (a9cVar.translatedText != null ? 16 : 0);
        this.b = i5;
        int i6 = i5 | (a9cVar.translatedPoll != null ? 32 : 0);
        this.b = i6;
        int i7 = i6 | (a9cVar.errorAllowedPriceStars != 0 ? 64 : 0);
        this.b = i7;
        int i8 = i7 | (a9cVar.errorNewPriceStars != 0 ? 128 : 0);
        this.b = i8;
        int i9 = i8 | (a9cVar.translatedVoiceTranscription != null ? 256 : 0);
        this.b = i9;
        int flag = TLObject.setFlag(i9, 1024, a9cVar.summaryText != null);
        this.b = flag;
        int flag2 = TLObject.setFlag(flag, 2048, a9cVar.translatedSummaryText != null);
        this.b = flag2;
        int flag3 = TLObject.setFlag(flag2, TLObject.FLAG_12, a9cVar.translatedSummaryLanguage != null);
        this.b = flag3;
        int flag4 = TLObject.setFlag(flag3, TLObject.FLAG_13, a9cVar.translatedRichMessage != null);
        this.b = flag4;
        b9c b9cVar = a9cVar.action;
        int flag5 = TLObject.setFlag(flag4, TLObject.FLAG_14, (b9cVar instanceof rac) && ((rac) b9cVar).comment_encrypted_preparing);
        this.b = flag5;
        int flag6 = TLObject.setFlag(flag5, 32768, a9cVar.voiceTranscriptionLocal);
        this.b = flag6;
        int flag7 = TLObject.setFlag(flag6, 65536, a9cVar.voiceTranscriptionWords != null);
        this.b = flag7;
        int flag8 = TLObject.setFlag(flag7, 131072, a9cVar.voiceTranscriptionExpanded);
        this.b = flag8;
        this.b = TLObject.setFlag(flag8, 262144, a9cVar.videoSpeechLanguage != null);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        byte b = this.a;
        TLObject tLObject = this.c;
        switch (b) {
            case 0:
                int readInt32 = inputSerializedData.readInt32(true);
                this.b = readInt32;
                a9c a9cVar = (a9c) tLObject;
                b9c b9cVar = a9cVar.action;
                if (b9cVar instanceof rac) {
                    rac racVar = (rac) b9cVar;
                    racVar.comment_encrypted_preparing = !racVar.comment_encrypted && TLObject.hasFlag(readInt32, TLObject.FLAG_14);
                }
                if ((this.b & 1) != 0) {
                    a9cVar.voiceTranscription = inputSerializedData.readString(z);
                }
                int i = this.b;
                a9cVar.voiceTranscriptionForce = (i & 2) != 0;
                a9cVar.summarizedOpen = (i & 512) != 0;
                a9cVar.voiceTranscriptionOpen = inputSerializedData.readBool(z);
                a9cVar.voiceTranscriptionFinal = inputSerializedData.readBool(z);
                a9cVar.voiceTranscriptionRated = inputSerializedData.readBool(z);
                a9cVar.voiceTranscriptionId = inputSerializedData.readInt64(z);
                a9cVar.premiumEffectWasPlayed = inputSerializedData.readBool(z);
                if ((this.b & 4) != 0) {
                    a9cVar.originalLanguage = inputSerializedData.readString(z);
                }
                if ((this.b & 8) != 0) {
                    a9cVar.translatedToLanguage = inputSerializedData.readString(z);
                }
                if ((this.b & 16) != 0) {
                    a9cVar.translatedText = h1d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                if ((this.b & 32) != 0) {
                    int readInt322 = inputSerializedData.readInt32(z);
                    a9cVar.translatedPoll = (dcf) TLObject.TLdeserialize((Class<dcf>) dcf.class, 613759672 != readInt322 ? null : new dcf(), inputSerializedData, readInt322, z);
                }
                if ((this.b & 64) != 0) {
                    a9cVar.errorAllowedPriceStars = inputSerializedData.readInt64(z);
                }
                if ((this.b & 128) != 0) {
                    a9cVar.errorNewPriceStars = inputSerializedData.readInt64(z);
                }
                if ((this.b & 256) != 0) {
                    a9cVar.translatedVoiceTranscription = h1d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                if (TLObject.hasFlag(this.b, 1024)) {
                    a9cVar.summaryText = h1d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                if (TLObject.hasFlag(this.b, 2048)) {
                    a9cVar.translatedSummaryText = h1d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                if (TLObject.hasFlag(this.b, TLObject.FLAG_12)) {
                    a9cVar.translatedSummaryLanguage = inputSerializedData.readString(z);
                }
                if (TLObject.hasFlag(this.b, TLObject.FLAG_13)) {
                    a9cVar.translatedRichMessage = prc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                a9cVar.voiceTranscriptionLocal = TLObject.hasFlag(this.b, 32768);
                a9cVar.voiceTranscriptionExpanded = TLObject.hasFlag(this.b, 131072);
                if (TLObject.hasFlag(this.b, 65536)) {
                    int readInt323 = inputSerializedData.readInt32(z);
                    a9cVar.voiceTranscriptionWords = new int[readInt323];
                    for (int i2 = 0; i2 < readInt323; i2++) {
                        a9cVar.voiceTranscriptionWords[i2] = inputSerializedData.readInt32(z);
                    }
                } else {
                    a9cVar.voiceTranscriptionWords = null;
                }
                a9cVar.videoSpeechLanguage = TLObject.hasFlag(this.b, 262144) ? inputSerializedData.readString(z) : null;
                break;
            default:
                int readInt324 = inputSerializedData.readInt32(true);
                this.b = readInt324;
                i0d i0dVar = (i0d) tLObject;
                i0dVar.translated = (readInt324 & 1) != 0;
                if ((readInt324 & 2) != 0) {
                    i0dVar.detectedLng = inputSerializedData.readString(z);
                }
                if ((this.b & 4) != 0) {
                    i0dVar.translatedText = h1d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                if ((this.b & 8) != 0) {
                    i0dVar.translatedLng = inputSerializedData.readString(z);
                    break;
                }
                break;
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        byte b = this.a;
        TLObject tLObject = this.c;
        switch (b) {
            case 0:
                outputSerializedData.writeInt32(1);
                a9c a9cVar = (a9c) tLObject;
                boolean z = a9cVar.voiceTranscriptionForce;
                int i = this.b;
                int i2 = z ? i | 2 : i & (-3);
                this.b = i2;
                int i3 = a9cVar.summarizedOpen ? i2 | 512 : i2 & (-513);
                this.b = i3;
                outputSerializedData.writeInt32(i3);
                if ((this.b & 1) != 0) {
                    outputSerializedData.writeString(a9cVar.voiceTranscription);
                }
                outputSerializedData.writeBool(a9cVar.voiceTranscriptionOpen);
                outputSerializedData.writeBool(a9cVar.voiceTranscriptionFinal);
                outputSerializedData.writeBool(a9cVar.voiceTranscriptionRated);
                outputSerializedData.writeInt64(a9cVar.voiceTranscriptionId);
                outputSerializedData.writeBool(a9cVar.premiumEffectWasPlayed);
                if ((this.b & 4) != 0) {
                    outputSerializedData.writeString(a9cVar.originalLanguage);
                }
                if ((this.b & 8) != 0) {
                    outputSerializedData.writeString(a9cVar.translatedToLanguage);
                }
                if ((this.b & 16) != 0) {
                    a9cVar.translatedText.serializeToStream(outputSerializedData);
                }
                if ((this.b & 32) != 0) {
                    a9cVar.translatedPoll.serializeToStream(outputSerializedData);
                }
                if ((this.b & 64) != 0) {
                    outputSerializedData.writeInt64(a9cVar.errorAllowedPriceStars);
                }
                if ((this.b & 128) != 0) {
                    outputSerializedData.writeInt64(a9cVar.errorNewPriceStars);
                }
                if ((this.b & 256) != 0) {
                    a9cVar.translatedVoiceTranscription.serializeToStream(outputSerializedData);
                }
                if (TLObject.hasFlag(this.b, 1024)) {
                    a9cVar.summaryText.serializeToStream(outputSerializedData);
                }
                if (TLObject.hasFlag(this.b, 2048)) {
                    a9cVar.translatedSummaryText.serializeToStream(outputSerializedData);
                }
                if (TLObject.hasFlag(this.b, TLObject.FLAG_12)) {
                    outputSerializedData.writeString(a9cVar.translatedSummaryLanguage);
                }
                if (TLObject.hasFlag(this.b, TLObject.FLAG_13)) {
                    a9cVar.translatedRichMessage.serializeToStream(outputSerializedData);
                }
                if (TLObject.hasFlag(this.b, 65536)) {
                    outputSerializedData.writeInt32(a9cVar.voiceTranscriptionWords.length);
                    for (int i4 : a9cVar.voiceTranscriptionWords) {
                        outputSerializedData.writeInt32(i4);
                    }
                }
                if (TLObject.hasFlag(this.b, 262144)) {
                    outputSerializedData.writeString(a9cVar.videoSpeechLanguage);
                    break;
                }
                break;
            default:
                i0d i0dVar = (i0d) tLObject;
                outputSerializedData.writeInt32(1);
                outputSerializedData.writeInt32(this.b);
                if ((this.b & 2) != 0) {
                    outputSerializedData.writeString(i0dVar.detectedLng);
                }
                if ((this.b & 4) != 0) {
                    i0dVar.translatedText.serializeToStream(outputSerializedData);
                }
                if ((this.b & 8) != 0) {
                    outputSerializedData.writeString(i0dVar.translatedLng);
                    break;
                }
                break;
        }
    }

    public o47(i0d i0dVar) {
        this.b = 0;
        this.c = i0dVar;
        boolean z = i0dVar.translated;
        this.b = z ? 1 : 0;
        int i = (z ? 1 : 0) + (i0dVar.detectedLng != null ? 2 : 0);
        this.b = i;
        int i2 = i + (i0dVar.translatedText != null ? 4 : 0);
        this.b = i2;
        this.b = i2 + (i0dVar.translatedLng != null ? 8 : 0);
    }
}
